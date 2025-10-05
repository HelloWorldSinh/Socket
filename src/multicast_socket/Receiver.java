package multicast_socket;

import java.io.IOException;
import java.net.*;

public class Receiver {

    public static final byte[] BUFFER = new byte[4096];

    public static void main(String[] args) {
        MulticastSocket socket = null;
        DatagramPacket inPacket = null;

        try {
            // Địa chỉ nhóm multicast
            InetAddress address = InetAddress.getByName(Sender.GROUP_ADDRESS);

            // Xác định card mạng (interface) sẽ dùng
            NetworkInterface ni = NetworkInterface.getByInetAddress(InetAddress.getLocalHost());
            // Nếu lỗi, bạn có thể dùng:
            // NetworkInterface ni = NetworkInterface.getByName("wlan0"); // Linux
            // hoặc NetworkInterface.getByName("eth0");

            // Tạo socket và gán port
            socket = new MulticastSocket(Sender.PORT);

            // Tham gia nhóm multicast (API mới)
            socket.joinGroup(new InetSocketAddress(address, Sender.PORT), ni);

            System.out.println("Joined multicast group: " + address);

            while (true) {
                inPacket = new DatagramPacket(BUFFER, BUFFER.length);
                socket.receive(inPacket);
                String msg = new String(BUFFER, 0, inPacket.getLength());
                System.out.println("From " + inPacket.getAddress() + " Msg : " + msg);
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            if (socket != null) socket.close();
        }
    }
}

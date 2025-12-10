package date_time;

import java.net.*;

public class UDPDateClient {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();

            byte[] data = "get time".getBytes();

            DatagramPacket packet = new DatagramPacket(
                    data, data.length,
                    InetAddress.getByName("localhost"), 3000);

			socket.send(packet);

            byte[] buffer = new byte[1024];
            DatagramPacket response = new DatagramPacket(buffer, buffer.length);
            socket.receive(response);

            String serverDate = new String(response.getData(), 0, response.getLength());
            System.out.println("SERVER TIME: " + serverDate);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package date_time;

import java.net.*;
import java.util.Date;

public class UDPDateServer {
	public static void main(String[] args) {
		try {
			DatagramSocket socket = new DatagramSocket(3000);
			System.out.println("UDP Date Server running on 3000...");

			while (true) {
				byte[] buffer = new byte[1024];
				DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

				socket.receive(packet);

				String now = new Date().toString();
				byte[] data = now.getBytes();

				DatagramPacket response = new DatagramPacket(data, data.length, packet.getAddress(), packet.getPort());

				socket.send(response);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

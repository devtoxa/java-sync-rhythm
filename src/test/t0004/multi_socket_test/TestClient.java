package test.t0004.multi_socket_test;

import java.net.Socket;
import java.util.UUID;

public class TestClient {
	public static void main(String[] args) {
		String hostname = "127.0.0.1";
		int port = 8080;
		try (Socket socket = new Socket(hostname, port)){
			System.out.println("Connected to the server.." + UUID.randomUUID());
			socket.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}

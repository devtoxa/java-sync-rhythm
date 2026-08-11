package test.t0001.socket_server_client_connect;

import java.net.Socket;

public class TestClient {
	public static void main(String[] args) {
		String hostname = "127.0.0.1";
		int port = 8080;
		try (Socket socket = new Socket(hostname, port)){
			System.out.println("Connected to the server..");
			socket.close();
		}catch(Exception e) {
			
		}
	}
}

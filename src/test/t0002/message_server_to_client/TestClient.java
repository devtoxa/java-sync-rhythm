package test.t0002.message_server_to_client;

import java.net.Socket;
import java.util.Scanner;

public class TestClient {
	public static void main(String[] args) {
		String hostname = "127.0.0.1";
		int port = 8080;
		try (Socket socket = new Socket(hostname, port)) {
			Scanner sc = null;
			sc = new Scanner(socket.getInputStream());
			System.out.println("Connected to the server..");
			while(sc.hasNext()) {
				System.out.println(sc.nextLine());
			}
			sc.close();
			socket.close();
		} catch (Exception e) {
			e.printStackTrace();
		} 
	}
}

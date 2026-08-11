package test.t0003.message_client_to_server;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class TestServer {

	public static void main(String[] args) {
		int port = 8080;

		try (ServerSocket serverSocket = new ServerSocket(port)) {
			Socket socket = serverSocket.accept();
			System.out.println("socket connected" + socket.getInetAddress());

			Scanner sc = new Scanner(socket.getInputStream());

			while (sc.hasNext()) {
				String str = sc.nextLine();
				System.out.println(str);
			}
			
			sc.close();
			socket.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

package test.t0001.socket_server_client_connect;

import java.net.ServerSocket;
import java.net.Socket;

public class TestServer {
	
	public static void main(String[] args) {
		int port = 8080;
		
		try (ServerSocket serverSocket = new ServerSocket(port)) {
			Socket socket = serverSocket.accept();
			System.out.println("socket connected" + socket.getInetAddress());
			socket.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}

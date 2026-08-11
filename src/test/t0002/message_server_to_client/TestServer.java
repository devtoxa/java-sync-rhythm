package test.t0002.message_server_to_client;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TestServer {
	
	public static void main(String[] args) {
		int port = 8080;
		
		try (ServerSocket serverSocket = new ServerSocket(port)) {
			Socket socket = serverSocket.accept();
			System.out.println("socket connected" + socket.getInetAddress());
			PrintWriter pw = new PrintWriter(socket.getOutputStream());
			pw.println("안녕하세요");
			pw.close();
			socket.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}

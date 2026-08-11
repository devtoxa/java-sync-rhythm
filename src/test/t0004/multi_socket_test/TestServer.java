package test.t0004.multi_socket_test;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class TestServer {

	public static void main(String[] args) {
		int port = 8080;
		try (ServerSocket serverSocket = new ServerSocket(port)) {
			ArrayList<Socket> socketList = new ArrayList<Socket>();
			for (int i = 0; i < 3; i++) {
				System.out.println("... client ?");
				Socket socket = serverSocket.accept();
				System.out.printf("socket connected %s %d \n" , socket.getInetAddress().toString(), i);
				socketList.add(socket);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

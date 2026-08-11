package test.t0003.message_client_to_server;

import java.io.PrintWriter;
import java.net.Socket;

public class TestClient {
	public static void main(String[] args) {
		String hostname = "127.0.0.1";
		int port = 8080;
		try (Socket socket = new Socket(hostname, port)) {
			
			PrintWriter pw = new PrintWriter(socket.getOutputStream());
			for ( int i=0; i<5;i++) {
				pw.println("안녕하세요"+(i+1));
				pw.flush();
				Thread.sleep(1000);
			}
			pw.close();
			socket.close();
		} catch (Exception e) {
			e.printStackTrace();
		} 
	}
}

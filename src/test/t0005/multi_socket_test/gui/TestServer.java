package test.t0005.multi_socket_test.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;

public class TestServer extends JFrame {
	private static final long serialVersionUID = 1L;
	private JTextArea outputTextArea;
	private JScrollPane inputScrollPane;
	private JScrollPane outputScrollPane;
	private JTextArea inputTextArea;
	private final int FRAME_WIDTH = 640;
	private final int FRAME_HEIGHT = 480;

	public TestServer() {
		setTitle("Test Server");

		inputTextArea = new JTextArea();
		inputTextArea.setLineWrap(true);
		outputTextArea = new JTextArea();
		outputScrollPane = new JScrollPane(outputTextArea);
		inputScrollPane = new JScrollPane(inputTextArea);
		inputScrollPane.setPreferredSize(new Dimension(FRAME_WIDTH, 50));
		outputTextArea.setEditable(false);
		outputScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		outputScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

		inputScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		inputScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		addEvent();
		add(outputScrollPane, BorderLayout.CENTER);
		add(inputScrollPane, BorderLayout.SOUTH);
		setSize(FRAME_WIDTH, FRAME_HEIGHT);
		setLocationRelativeTo(null);
		setAlwaysOnTop(true);
		setResizable(false);
		setVisible(true);
		
		initServer();
	}

	private void addEvent() {

		inputTextArea.getInputMap().put(KeyStroke.getKeyStroke("ENTER"), "submit");
		inputTextArea.getActionMap().put("submit", new AbstractAction() {
			public void actionPerformed(ActionEvent e) {
				System.out.println(inputTextArea.getText());
				inputTextArea.setText(""); // 텍스트창 초기화
			}
		});

		inputTextArea.getInputMap().put(KeyStroke.getKeyStroke("shift ENTER"), "insert-break");

	}

	private void initServer() {
		int port = 8080;
		try (ServerSocket serverSocket = new ServerSocket(port)) {
			ArrayList<Socket> socketList = new ArrayList<Socket>();
			for (int i = 0; i < 3; i++) {
				outputTextArea.append("... client ?\n");
				Socket socket = serverSocket.accept();
				outputTextArea.append(
						"..socket connected " + socket.getInetAddress().toString() + " -> " + (i + 1) + "/3 \n");

				socketList.add(socket);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] args) {
		new TestServer();
	}
}

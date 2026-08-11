package test.t0005.multi_socket_test.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.net.Socket;

import javax.swing.AbstractAction;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;

public class TestClient extends JFrame {
	private static final long serialVersionUID = 1L;
	private JTextArea outputTextArea;
	private JScrollPane inputScrollPane;
	private JScrollPane outputScrollPane;
	private JTextArea inputTextArea;
	private final int FRAME_WIDTH = 640;
	private final int FRAME_HEIGHT = 480;

	public TestClient() {
		setTitle("Test Client");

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
		try {
			Socket socket = new Socket("127.0.0.1", 8080);
			outputTextArea.append("... server ?\n");
			outputTextArea.append("..socket connected " + socket.getInetAddress().toString() + " -> 접속 성공");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] args) {
		new TestClient();
	}
}
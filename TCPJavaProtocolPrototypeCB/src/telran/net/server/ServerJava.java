package telran.net.server;

import java.net.ServerSocket;
import java.net.Socket;

public class ServerJava implements Runnable {
	
	//Что делает:
	//Это главный сервер, который слушает определённый порт (например, 5000).
	//Принимает новых клиентов (serverSocket.accept()).
	//Для каждого создаёт ServerClientJava.
	
	int port;
	ProtocolJava protocol;
	ServerSocket serverSocket;
	
	//boolean isRunning;

	public ServerJava(int port, ProtocolJava protocol) throws Exception {
		super();
		this.port = port;
		this.protocol = protocol;
		this.serverSocket = new ServerSocket(port);
	}
	
//	public void shutdown() {
//		isRunning = false;
//		try {
//			if(serverSocket != null) {
//				serverSocket.close();
//			}
//			System.out.println("Server correctly shutdowned");
//		}catch (Exception e) {
//			System.out.println(e.getMessage());
//		}
//		
//	}

	@Override
	public void run() {
		
		System.out.println("Server runs at port " + port);
		
		try {
			while (true) {
			//while(isRunning) {
				Socket clientSocket = serverSocket.accept();
				ServerClientJava worker = new ServerClientJava(clientSocket, protocol);
				worker.run();
				//new Thread(() -> worker.run()).start();
//				Thread clientThread = new Thread(() -> worker.run());
//				clientThread.setDaemon(true);
//				clientThread.start();
				}
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

}

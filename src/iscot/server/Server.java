package iscot.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

	private static int nextId = 1;
	ServerSocket servidor = null;

	public static synchronized int generateId() {
		return nextId++;

	}

	public static void main(String[] args) throws IOException {
		int porto = 1234;
		int porto2 = 41;

		try {

			ServerSocket servidor = new ServerSocket(porto);

			System.out.println("Servidor IscoT iniciado no porto " + porto);

			while (true) {
				
				Socket cliente = servidor.accept();
				System.out.println("Cliente ligado: " + cliente.getRemoteSocketAddress());

				ClientHandler clientHandler = new ClientHandler(cliente);
				clientHandler.start();
			}
		} catch (IOException e) {
			System.err.println("Erro no servidor" +e.getMessage());
		}
	}
}
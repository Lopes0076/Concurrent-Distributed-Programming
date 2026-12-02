package iscot.server;

import iscot.enums.Areas;
import iscot.enums.TopicType;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import iscot.events.Event;
import iscot.events.SensorEvent;
import iscot.events.HighLevelOrderEvent;
import iscot.enums.Type;
import iscot.events.Event;
import iscot.events.SensorEvent;
import iscot.events.HighLevelOrderEvent;
import iscot.enums.Type;

public class Server {

	private static int nextId = 1;
	ServerSocket servidor = null;
	private static final List<ClientHandler> clientes = new ArrayList<>();
	private static final List<Topic> topicos = new ArrayList<>();

	public static synchronized int generateId() {
		return nextId++;

	}

	public static void main(String[] args) throws IOException {
		int porto = 1234;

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
			System.err.println("Erro no servidor" + e.getMessage());
		}
	}

	public static synchronized void addClient(ClientHandler cliente) {
		clientes.add(cliente);
		System.out.println("Clientes registados: " + clientes);
	}

	public static synchronized void removeClient(ClientHandler cliente) {
		clientes.remove(cliente);

		for (Topic topico : topicos) {
			topico.removerSubscritor(cliente);
		}
	}

	public static void encaminharEvento(Event evento)
			throws IOException {

		TopicType tipo;

		if (evento instanceof SensorEvent) {
			tipo = ((SensorEvent) evento).getTopicType();

		} else if (evento instanceof HighLevelOrderEvent) {
			tipo = ((HighLevelOrderEvent) evento).getTopicType();

		} else {
			return;
		}

		Topic topico = getTopic(evento.getArea(), tipo);

		topico.publicar(evento);
	}

	public static synchronized Topic getTopic(Areas area, TopicType tipo) {

		for (Topic topico : topicos) {
			if (topico.getArea() == area && topico.getTipo() == tipo) {
				return topico;
			}
		}

		Topic novoTopico = new Topic(area, tipo);
		topicos.add(novoTopico);

		novoTopico.start();

		return novoTopico;
	}
}
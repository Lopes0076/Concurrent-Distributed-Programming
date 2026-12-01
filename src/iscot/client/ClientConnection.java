package iscot.client;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import iscot.events.Event;
import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.events.RegistrationEvent;
import java.util.List;
import iscot.enums.TopicType;

public class ClientConnection {

	private Socket socket;
	private ObjectOutputStream out;
	private ObjectInputStream in;
	private int id;

	public int getId() {
		return id;
	}

	public ClientConnection(String ip, int porto, Areas area, Type tipo, List<TopicType> subscricoes) throws IOException, ClassNotFoundException {

		socket = new Socket(ip, porto);

		out = new ObjectOutputStream(socket.getOutputStream());
		out.flush();
		in = new ObjectInputStream(socket.getInputStream());

		RegistrationEvent registo = new RegistrationEvent(area, tipo, subscricoes);

		out.writeObject(registo);
		out.flush();
		id = (Integer) in.readObject();
		System.out.println("id: " + id);

		System.out.println("Registo enviado ao servidor!");
	}

	public Event receiveEvent() throws IOException, ClassNotFoundException {
		return (Event) in.readObject();
	}

	public synchronized void sendEvent(Event evento) throws IOException {
		out.writeObject(evento);
		out.flush();
	}
}
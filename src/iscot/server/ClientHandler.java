package iscot.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import iscot.enums.Type;
import iscot.events.RegistrationEvent;

public class ClientHandler extends Thread {

	private Socket cliente; // a ligação a este cliente
	private int clientId;
	private ObjectOutputStream out;
	private ObjectInputStream in;

	public ClientHandler(Socket cliente) {
		this.cliente = cliente; // recebe o socket do Server
	}

	@Override
	public void run() { 
		try {
			
			out = new ObjectOutputStream(cliente.getOutputStream());
			out.flush();
			in = new ObjectInputStream(cliente.getInputStream());
			RegistrationEvent registo = (RegistrationEvent) in.readObject();

			if (registo.getType() != Type.SENSOR && registo.getType()!= Type.ACTUATOR && registo.getType() != Type.DECIDER) {

				System.out.println("Tipo de cliente inválido!");
				return;
			}

			clientId = Server.generateId();
			out.writeObject(clientId);
			out.flush();
			//dasdasdasd
			
			System.out.println("Cliente registado!");
			System.out.println("ID do cliente: " + clientId);
			System.out.println("Tipo: " + registo.getType());
			System.out.println("Área: " + registo.getArea());
			

		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		} finally {
			try {
				cliente.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}
package iscot.server;

import java.util.Queue;
import java.util.LinkedList;
import iscot.enums.TopicType;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import iscot.events.Event;
import iscot.enums.Type;
import iscot.events.RegistrationEvent;
import iscot.enums.Areas;

public class ClientHandler extends Thread {

    private Socket cliente; // a ligação a este cliente
    private int clientId;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private Areas area;
    private Type tipo;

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

            if (registo.getType() != Type.SENSOR && registo.getType() != Type.ACTUATOR
                    && registo.getType() != Type.DECIDER) {

                System.out.println("Tipo de cliente inválido!");
                return;
            }

            clientId = Server.generateId();
            out.writeObject(clientId);
            out.flush();
            // dasdasdasd

            System.out.println("Cliente registado!");
            System.out.println("ID do cliente: " + clientId);
            System.out.println("Tipo: " + registo.getType());
            System.out.println("Área: " + registo.getArea());

            tipo = registo.getType();
            area = registo.getArea();

            Server.addClient(this);

            for (TopicType tipoTopico : registo.getSubscricoes()) {

                Topic topico = MessageBroker.getTopic(area, tipoTopico);

                topico.adicionarSubscritor(this);

                CHSThread sender = new CHSThread(this, topico);

                sender.start();
            }

            while (true) {
                Event evento = (Event) in.readObject();
                System.out.println("Evento recebido: " + evento);
                MessageBroker.encaminharEvento(evento);
            }

        } catch (IOException | ClassNotFoundException | InterruptedException e) {
            e.printStackTrace();
        } finally {
            try {
                Server.removeClient(this);
                cliente.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public Type getType() {
        return tipo;
    }

    public Areas getArea() {
        return area;
    }

    public synchronized void sendEvent(Event evento) throws IOException {
        out.writeObject(evento);
        out.flush();
    }
}
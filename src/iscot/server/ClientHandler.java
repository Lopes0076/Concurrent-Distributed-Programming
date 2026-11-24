package iscot.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;
import iscot.events.RegistrationEvent;
import iscot.enums.Type;

public class ClientHandler extends Thread {

    private Socket cliente; // a ligação a este cliente
    private int clientId;

    public ClientHandler(Socket cliente) {
        this.cliente = cliente; // recebe o socket do Server
    }

    @Override
    public void run() { // é isto que corre na thread nova
        try {
            ObjectInputStream in = new ObjectInputStream(cliente.getInputStream());
            RegistrationEvent registo = (RegistrationEvent) in.readObject();

            if (registo.getType() != Type.SENSOR &&
                    registo.getType() != Type.DECIDER &&
                    registo.getType() != Type.ACTUATOR) {

                System.out.println("Tipo de cliente inválido!");
                return;
            }

            clientId = Server.generateId();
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
package iscot.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.Socket;
import iscot.events.RegistrationEvent;

public class ClientHandler extends Thread {

    private Socket cliente;            // a ligação a este cliente

    public ClientHandler(Socket cliente) {
        this.cliente = cliente;        // recebe o socket do Server
    }

    @Override
    public void run() {                // é isto que corre na thread nova
        try {
            ObjectInputStream in = new ObjectInputStream(cliente.getInputStream());
            RegistrationEvent registo = (RegistrationEvent) in.readObject();

            System.out.println("Cliente registado!");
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
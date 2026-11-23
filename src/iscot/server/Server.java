
package iscot.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.ObjectInputStream;
import iscot.events.RegistrationEvent;

public class Server {

    public static void main(String[] args) throws IOException {

        int porto = 1234;

        try (ServerSocket servidor = new ServerSocket(porto)) {

            System.out.println("Servidor IscoT iniciado no porto " + porto);

            while (true) {

                Socket cliente = servidor.accept();

                System.out.println(
                        "Cliente ligado: " + cliente.getRemoteSocketAddress());

                new Thread(() -> {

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

                }).start();
            }
        }
    }
}
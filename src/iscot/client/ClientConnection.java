package iscot.client;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;

import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.events.RegistrationEvent;

public class ClientConnection {

    private Socket socket;
    private ObjectOutputStream out;

    public ClientConnection(String ip, int porto,
                            Areas area, Type tipo)
            throws IOException {

        socket = new Socket(ip, porto);

        out = new ObjectOutputStream(socket.getOutputStream());

        RegistrationEvent registo =
            new RegistrationEvent(area, tipo);

        out.writeObject(registo);
        out.flush();

        System.out.println("Registo enviado ao servidor!");
    }
}
package iscot.server;

import java.io.IOException;
import iscot.events.Event;

public class CHSThread extends Thread {

    private ClientHandler cliente;
    private Topic topico;

    public CHSThread(ClientHandler cliente, Topic topico) {
        this.cliente = cliente;
        this.topico = topico;
    }

    @Override
    public void run() {

        try {
            while (true) {

                Event evento = topico.consultarEvento(cliente);

                if (evento == null) {
                    break;
                }

                cliente.sendEvent(evento);
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
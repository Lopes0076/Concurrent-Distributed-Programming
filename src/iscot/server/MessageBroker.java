package iscot.server;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

import iscot.enums.Areas;
import iscot.enums.TopicType;
import iscot.events.Event;
import iscot.events.SensorEvent;
import iscot.events.HighLevelOrderEvent;

public class MessageBroker {

    private static final List<Topic> topicos = new ArrayList<>();

    public static synchronized Topic getTopic(Areas area, TopicType tipo) {

        for (Topic topico : topicos) {
            if (topico.getArea() == area && topico.getTipo() == tipo) {
                return topico;
            }
        }

        Topic novoTopico = new Topic(area, tipo);
        topicos.add(novoTopico);

        return novoTopico;
    }

    public static void encaminharEvento(Event evento)
            throws IOException, InterruptedException {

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

    public static synchronized void removerSubscritor(ClientHandler cliente) {

        for (Topic topico : topicos) {
            topico.removerSubscritor(cliente);
        }
    }

    public static synchronized Event checkEvento(ClientHandler cliente)
            throws InterruptedException {

        while (true) {

            for (Topic topico : topicos) {

                Event evento = topico.tryConsultarEvento(cliente);

                if (evento != null) {
                    return evento;
                }
            }

            MessageBroker.class.wait();
        }
    }

    public static synchronized void notificarEvento() {
        MessageBroker.class.notifyAll();
    }
}
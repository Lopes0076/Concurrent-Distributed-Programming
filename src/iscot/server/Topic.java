package iscot.server;

import java.util.ArrayList;
import java.util.List;
import iscot.events.Event;
import java.io.IOException;
import iscot.enums.Areas;
import iscot.enums.TopicType;

public class Topic {

    private Areas area;
    private TopicType tipo;

    private List<ClientHandler> subscritores = new ArrayList<>();

    public Topic(Areas area, TopicType tipo) {
        this.area = area;
        this.tipo = tipo;
    }

    public Areas getArea() {
        return area;
    }

    public TopicType getTipo() {
        return tipo;
    }

    public synchronized void adicionarSubscritor(ClientHandler cliente) {
        subscritores.add(cliente);

        System.out.println("Topico: " + tipo);
    System.out.println("Area: " + area);
    System.out.println("Numero de subscritores: " + subscritores.size());
    }

    public synchronized void removerSubscritor(ClientHandler cliente) {
        subscritores.remove(cliente);
    }

    public synchronized void publicar(Event evento) throws IOException {

    for (ClientHandler cliente : subscritores) {
        cliente.sendEvent(evento);
    }
}
}
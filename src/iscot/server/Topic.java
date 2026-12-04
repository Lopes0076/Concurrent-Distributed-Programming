package iscot.server;

import java.util.Queue;
import java.util.LinkedList;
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
    private Queue<Event> eventos = new LinkedList<>();
    private List<ClientHandler> clientesPendentes = new ArrayList<>();
    private ModifiedCountdownLatch latch;
    private boolean consumoIniciado = false;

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

        clientesPendentes.remove(cliente);

        notifyAll();
    }

    public void publicar(Event evento)
            throws InterruptedException {

        synchronized (this) {

            eventos.add(evento);

            while (consumoIniciado || eventos.peek() != evento) {
                wait();
            }

            iniciarConsumo();
        }

        MessageBroker.notificarEvento();

        System.out.println("A aguardar consumo: " + tipo);

        aguardarConsumo(5000);

        System.out.println("Consumo terminado: " + tipo);

        removerEvento();
    }

    public synchronized Event consultarEvento(ClientHandler cliente)
            throws InterruptedException {

        while (eventos.isEmpty() || !consumoIniciado
                || !clientesPendentes.contains(cliente)) {

            if (!subscritores.contains(cliente)) {
                return null;
            }

            wait();
        }

        clientesPendentes.remove(cliente);

        System.out.println("Evento consultado: " + tipo
    + " | Clientes pendentes: " + clientesPendentes.size());

        latch.countdown();

        return eventos.peek();
    }

    public synchronized Event tryConsultarEvento(ClientHandler cliente) {

        if (eventos.isEmpty() || !consumoIniciado
                || !clientesPendentes.contains(cliente)) {

            return null;
        }

        clientesPendentes.remove(cliente);

        System.out.println("Evento consultado: " + tipo
    + " | Clientes pendentes: " + clientesPendentes.size());
    
        latch.countdown();

        return eventos.peek();
    }

    public synchronized void removerEvento() {

        eventos.poll();

        clientesPendentes.clear();

        consumoIniciado = false;

        notifyAll();
    }

    public synchronized void iniciarConsumo() {

        clientesPendentes = new ArrayList<>(subscritores);

        latch = new ModifiedCountdownLatch(clientesPendentes.size());

        consumoIniciado = true;

        notifyAll();
    }

    public void aguardarConsumo(int waitPeriod)
            throws InterruptedException {

        latch.await(waitPeriod);
    }

}
package iscot.client;

import java.awt.BorderLayout;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.Socket;
import java.io.IOException;
import java.io.ObjectOutputStream;
import iscot.events.RegistrationEvent;
import iscot.enums.Type;
import javax.swing.JFrame;
import javax.swing.JPanel;

import iscot.client.gui.SensorControl;
import iscot.enums.Areas;
import iscot.events.GroundMoistureSensorEvent;
import iscot.events.RegistrationEvent;

public class GroundMoistureSensor {

    public static void main(String[] args)
            throws NumberFormatException, InterruptedException, IOException {

        if (args.length != 3) {
            System.err.println("Invalid arguments!");
        }
        else {
            Socket socket = new Socket(args[0], Integer.parseInt(args[1]));

System.out.println("Ligado ao servidor!");

Areas area = Areas.valueOf(args[2]);

ObjectOutputStream out =
    new ObjectOutputStream(socket.getOutputStream());

RegistrationEvent registo =
    new RegistrationEvent(area, Type.SENSOR);

out.writeObject(registo);
out.flush();

System.out.println("Registo enviado ao servidor!");

            JFrame janela = new JFrame("Humidade do solo em " + area);
            janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JPanel painel = new JPanel();
            painel.setLayout(new BorderLayout());

            SensorControl sensorControl = new SensorControl(
                "🌱",
                "Humidade do solo - " + area,
                "%",
                0, 100, 1, 50,
                valor -> {
                    GroundMoistureSensorEvent evento =
                        new GroundMoistureSensorEvent(area, valor);

                    System.out.println("Evento: GroundMoistureSensorEvent");
                    System.out.println("Área: " + evento.getArea());
                    System.out.println("Humidade do solo: " + evento.getValue() + "%");
                }
            );

            painel.add(sensorControl, BorderLayout.CENTER);
            janela.setContentPane(painel);
            janela.setLocation(600, 400);
            janela.setMinimumSize(janela.getSize());
            janela.pack();
            janela.setVisible(true);
        }
    }
}
package iscot.client;

import java.util.List;
import iscot.enums.TopicType;
import java.net.Socket;
import java.io.IOException;
import java.io.ObjectOutputStream;
import iscot.events.RegistrationEvent;
import iscot.enums.Type;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import iscot.client.gui.LightIcon;
import iscot.enums.Areas;
import iscot.events.AreaLightingOrderEvent;

public class Light {

    public static void main(String[] args)
            throws InterruptedException, IOException, NumberFormatException, ClassNotFoundException {

        if (args.length != 3) {
            System.err.println("Invalid arguments!");
            return;
        }

        Areas area = Areas.valueOf(args[2]);

        ClientConnection connection = new ClientConnection(
                args[0], Integer.parseInt(args[1]), area, Type.ACTUATOR, List.of(TopicType.LIGHTING_ORDER));

        JFrame janela = new JFrame("Iluminação - " + area);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new BorderLayout());

        LightIcon luz = new LightIcon();
        painel.add(luz, BorderLayout.CENTER);

        janela.setContentPane(painel);
        janela.setSize(300, 250);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

        while (true) {
            AreaLightingOrderEvent ordem = (AreaLightingOrderEvent) connection.receiveEvent();

            luz.setLigada(ordem.isActive());
        }
    }
}
package iscot.client;

import java.util.List;
import iscot.enums.TopicType;
import java.net.Socket;
import java.io.IOException;
import java.io.ObjectOutputStream;
import iscot.events.RegistrationEvent;
import iscot.enums.Type;
import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import iscot.client.gui.Historico;
import iscot.client.gui.IrrigationIcon;
import iscot.enums.Areas;
import iscot.events.AreaIrrigationOrderEvent;

public class Irrigation {

    public static void main(String[] args)
            throws InterruptedException, IOException, NumberFormatException, ClassNotFoundException {

        if (args.length != 3) {
            System.err.println("Invalid arguments!");
            return;
        }

        Areas area = Areas.valueOf(args[2]);

        ClientConnection connection = new ClientConnection(
                args[0], Integer.parseInt(args[1]), area, Type.ACTUATOR, List.of(TopicType.IRRIGATION_ORDER));
        JFrame janela = new JFrame("Rega - " + area);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new BorderLayout());

        IrrigationIcon rega = new IrrigationIcon();
        painel.add(rega, BorderLayout.CENTER);
        Historico historico = new Historico("Histórico - Rega - " + area);

        JButton botaoHistorico = new JButton("Histórico");

        botaoHistorico.addActionListener(e -> historico.setVisible(true));

        painel.add(botaoHistorico, BorderLayout.SOUTH);

        janela.setContentPane(painel);
        janela.setSize(300, 250);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

        while (true) {
            AreaIrrigationOrderEvent ordem = (AreaIrrigationOrderEvent) connection.receiveEvent();

            if (rega.isAtiva() != ordem.isActive()) {

                rega.setAtiva(ordem.isActive());

                if (ordem.isActive()) {
                    historico.adicionarAcao("Rega ligada");
                } else {
                    historico.adicionarAcao("Rega desligada");
                }
            }
        }
    }
}
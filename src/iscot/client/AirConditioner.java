package iscot.client;
import java.net.Socket;
import java.io.IOException;
import java.io.ObjectOutputStream;
import iscot.events.RegistrationEvent;
import iscot.enums.Type;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import iscot.client.gui.ACIcon;
import iscot.enums.Areas;
import iscot.enums.AirConditioningMode;
import iscot.events.AreaTemperatureOrderEvent;

public class AirConditioner {

    public static void main(String[] args)
        throws InterruptedException, IOException {

    if (args.length != 3) {
        System.err.println("Invalid arguments!");
        return;
    }

    Areas area = Areas.valueOf(args[2]);

ClientConnection connection = new ClientConnection(
    args[0], Integer.parseInt(args[1]), area, Type.ACTUATOR);

        JFrame janela = new JFrame("Ar condicionado - " + area);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new BorderLayout());

        ACIcon ac = new ACIcon();
        painel.add(ac, BorderLayout.CENTER);

        janela.setContentPane(painel);
        janela.setSize(300, 250);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

        Thread.sleep(5000);

        AreaTemperatureOrderEvent ordem =
            new AreaTemperatureOrderEvent(area, true, 22);

        if (ordem.isActive()) {
            ac.setTemperatura(ordem.getTargetTemperature());
            ac.setModo(AirConditioningMode.Frio);
        } else {
            ac.setModo(AirConditioningMode.Desligado);
        }
    }
}
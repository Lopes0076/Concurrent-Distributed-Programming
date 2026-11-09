package iscot.client;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import iscot.client.gui.ACIcon;
import iscot.enums.Areas;
import iscot.enums.AirConditioningMode;
import iscot.events.AreaTemperatureOrderEvent;

public class AirConditioner {

    public static void main(String[] args)
            throws InterruptedException {

        Areas area = Areas.LivingRoom;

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
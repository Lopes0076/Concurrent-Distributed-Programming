package iscot.client;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import iscot.client.gui.LightIcon;
import iscot.enums.Areas;
import iscot.events.AreaLightingOrderEvent;

public class Light {

    public static void main(String[] args)
            throws InterruptedException {

        Areas area = Areas.LivingRoom;

        JFrame janela = new JFrame("Iluminação - " + area);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new BorderLayout());

        LightIcon luz = new LightIcon();
        painel.add(luz, BorderLayout.CENTER);

        janela.setContentPane(painel);
        janela.setSize(300, 250);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

        Thread.sleep(5000);

        AreaLightingOrderEvent ordem =
            new AreaLightingOrderEvent(area, true);

        luz.setLigada(ordem.isActive());
    }
}
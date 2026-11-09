package iscot.client;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

import iscot.client.gui.IrrigationIcon;
import iscot.enums.Areas;
import iscot.events.AreaIrrigationOrderEvent;

public class Irrigation {

    public static void main(String[] args)
            throws InterruptedException {

        Areas area = Areas.Garden;

        JFrame janela = new JFrame("Rega - " + area);
        janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel(new BorderLayout());

        IrrigationIcon rega = new IrrigationIcon();
        painel.add(rega, BorderLayout.CENTER);

        janela.setContentPane(painel);
        janela.setSize(300, 250);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);

        Thread.sleep(5000);

        AreaIrrigationOrderEvent ordem =
            new AreaIrrigationOrderEvent(area, true);

        rega.setAtiva(ordem.isActive());
    }
}
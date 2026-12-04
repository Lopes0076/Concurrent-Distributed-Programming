package iscot.client;

import java.util.List;
import iscot.enums.TopicType;
import iscot.events.AreaVentilationOrderEvent;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import iscot.events.RegistrationEvent;
import iscot.client.gui.Historico;
import iscot.client.gui.LightIcon;
import iscot.client.gui.VentilatorIcon;
import iscot.enums.Areas;
import iscot.enums.Type;

public class Ventilator {

	/**
	 * 
	 * @param server    address and port
	 * @param roomName: string
	 * @throws IOException
	 * @throws UnknownHostException
	 * @throws NumberFormatException
	 * @throws InterruptedException
	 * @throws ClassNotFoundException
	 */
	public static void main(String[] args) throws NumberFormatException, UnknownHostException, IOException,
			InterruptedException, ClassNotFoundException {
		if (args.length != 3) {
			System.err.println("Invalid arguments!");
		} else {
			Areas area = Areas.valueOf(args[2]);

			ClientConnection connection = new ClientConnection(
					args[0], Integer.parseInt(args[1]), area, Type.ACTUATOR, List.of(TopicType.VENTILATION_ORDER));

			JFrame janela = new JFrame("Ventilador em " + area);
			janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

			// Criar os componentes gráficos
			JPanel painel = new JPanel();
			painel.setLayout(new BorderLayout());
			VentilatorIcon ventilator = new VentilatorIcon();
			painel.add(ventilator, BorderLayout.CENTER);

			Historico historico = new Historico("Histórico - Ventilador - " + area);

			JButton botaoHistorico = new JButton("Histórico");

			botaoHistorico.addActionListener(e -> historico.setVisible(true));

			painel.add(botaoHistorico, BorderLayout.SOUTH);

			janela.setContentPane(painel);
			janela.setLocation(600, 400);
			janela.setMinimumSize(janela.getSize());
			janela.pack();
			janela.setVisible(true);

			while (true) {
				AreaVentilationOrderEvent ordem = (AreaVentilationOrderEvent) connection.receiveEvent();

				if (ventilator.isLigado() != ordem.isActive()) {

					ventilator.setAtivo(ordem.isActive());

					if (ordem.isActive()) {
						historico.adicionarAcao("Ventilador ligado");
					} else {
						historico.adicionarAcao("Ventilador desligado");
					}
				}
			}
		}
	}
}

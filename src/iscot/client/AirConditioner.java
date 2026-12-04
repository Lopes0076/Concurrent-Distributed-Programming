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
import iscot.events.Event;
import iscot.events.AreaVentilationOrderEvent;
import iscot.client.gui.ACIcon;
import iscot.enums.Areas;
import iscot.enums.AirConditioningMode;
import iscot.events.AreaTemperatureOrderEvent;

public class AirConditioner {

	public static void main(String[] args)
			throws InterruptedException, IOException, NumberFormatException, ClassNotFoundException {

		if (args.length != 3) {
			System.err.println("Invalid arguments!");
			return;
		}

		Areas area = Areas.valueOf(args[2]);

		ClientConnection connection = new ClientConnection(
				args[0], Integer.parseInt(args[1]), area, Type.ACTUATOR,
				List.of(TopicType.TEMPERATURE_ORDER, TopicType.VENTILATION_ORDER));

		JFrame janela = new JFrame("Ar condicionado - " + area);
		janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel painel = new JPanel(new BorderLayout());

		ACIcon ac = new ACIcon();
		painel.add(ac, BorderLayout.CENTER);

		janela.setContentPane(painel);
		janela.setSize(300, 250);
		janela.setLocationRelativeTo(null);
		janela.setVisible(true);

		AirConditioningMode modoTemperatura = AirConditioningMode.Desligado;
		boolean precisaVentilar = false;

		while (true) {

			Event evento = connection.receiveEvent();

			if (evento instanceof AreaTemperatureOrderEvent) {

				AreaTemperatureOrderEvent ordem = (AreaTemperatureOrderEvent) evento;

				modoTemperatura = ordem.getModo();

				if (ordem.isActive()) {
					ac.setTemperatura(ordem.getTargetTemperature());
				}

			} else if (evento instanceof AreaVentilationOrderEvent) {

				AreaVentilationOrderEvent ordem = (AreaVentilationOrderEvent) evento;

				precisaVentilar = ordem.isActive();
			}

			if (modoTemperatura != AirConditioningMode.Desligado) {
				ac.setModo(modoTemperatura);
			} else if (precisaVentilar) {
				ac.setModo(AirConditioningMode.Ventilação);
			} else {
				ac.setModo(AirConditioningMode.Desligado);
			}

			System.out.println("Modo atual: " + ac.getModo());
		}
	}
}
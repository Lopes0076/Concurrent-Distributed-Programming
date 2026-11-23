package iscot.client;

import iscot.events.HumiditySensorEvent;
import java.awt.BorderLayout;
import java.io.IOException;
import java.net.Socket;
import javax.swing.JFrame;
import javax.swing.JPanel;
import iscot.client.gui.LightIcon;
import iscot.client.gui.SensorControl;
import iscot.enums.Areas;
import iscot.enums.Type;
import java.io.IOException;
import java.io.ObjectOutputStream;
import iscot.events.RegistrationEvent;
import iscot.enums.Type;

public class HumiditySensor {

	/**
	 * 
	 * @param server    address and port
	 * @param roomName: string
	 * @throws IOException
	 * @throws UnknownHostException
	 * @throws NumberFormatException
	 * @throws InterruptedException
	 */
	public static void main(String[] args) throws NumberFormatException, InterruptedException, IOException {
		if (args.length != 3) {
			System.err.println("Invalid arguments!");
		} else {
			Socket socket = new Socket(args[0], Integer.parseInt(args[1]));

			System.out.println("Ligado ao servidor!");

			Areas area = Areas.valueOf(args[2]);

			ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());

			RegistrationEvent registo = new RegistrationEvent(area, Type.SENSOR);

			out.writeObject(registo);
			out.flush();

			System.out.println("Registo enviado ao servidor!");

			JFrame janela = new JFrame("Humidade em " + area);
			janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

			// Criar os componentes gráficos
			JPanel painel = new JPanel();
			painel.setLayout(new BorderLayout());
			SensorControl sensorControl = new SensorControl("☀", "Humidade - " + area, "%",
					0, 100, 1, 50,
					valor -> {
						HumiditySensorEvent evento = new HumiditySensorEvent(area, valor);

						System.out.println("Evento: HumiditySensorEvent");
						System.out.println("Área: " + evento.getArea());
						System.out.println("Humidade: " + evento.getValue() + "%");
					});
			painel.add(sensorControl, BorderLayout.CENTER);
			janela.setContentPane(painel);
			janela.setLocation(600, 400);
			janela.setMinimumSize(janela.getSize());
			janela.pack();
			janela.setVisible(true);

		}
	}

}

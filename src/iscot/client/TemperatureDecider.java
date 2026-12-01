package iscot.client;

import java.util.List;
import iscot.enums.TopicType;
import java.io.IOException;
import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.enums.AirConditioningMode;
import iscot.events.TemperatureSensorEvent;
import iscot.events.AreaTemperatureOrderEvent;

public class TemperatureDecider {

    private static final double LIMITE_MIN = 18.0;
    private static final double LIMITE_MAX = 25.0;
    private static final double TEMPERATURA_ALVO = 22.0;

    public static void main(String[] args)
            throws IOException, ClassNotFoundException {

        if (args.length != 3) {
            System.err.println("Invalid arguments!");
            return;
        }

        Areas area = Areas.valueOf(args[2]);

        ClientConnection connection = new ClientConnection(
            args[0], Integer.parseInt(args[1]), area, Type.DECIDER, List.of(TopicType.TEMPERATURE));

        while (true) {

            TemperatureSensorEvent evento =
                (TemperatureSensorEvent) connection.receiveEvent();

            AirConditioningMode modo;

            if (evento.getValue() < LIMITE_MIN) {
                modo = AirConditioningMode.Aquecimento;
            } else if (evento.getValue() > LIMITE_MAX) {
                modo = AirConditioningMode.Frio;
            } else {
                modo = AirConditioningMode.Desligado;
            }

            boolean ativo = ( modo != AirConditioningMode.Desligado );

            AreaTemperatureOrderEvent ordem =
                new AreaTemperatureOrderEvent(
                    area, ativo, TEMPERATURA_ALVO, modo);

            connection.sendEvent(ordem);
        }
    }
}
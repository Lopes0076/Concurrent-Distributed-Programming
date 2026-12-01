package iscot.client;

import java.io.IOException;
import java.util.List;
import iscot.enums.TopicType;
import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.events.LightSensorEvent;
import iscot.events.AreaLightingOrderEvent;

public class LightDecider {

    private static final double LIMITE_LUZ = 30.0;

    public static void main(String[] args)
            throws IOException, ClassNotFoundException {

        if (args.length != 3) {
            System.err.println("Invalid arguments!");
            return;
        }

        Areas area = Areas.valueOf(args[2]);

        ClientConnection connection = new ClientConnection(
            args[0], Integer.parseInt(args[1]), area, Type.DECIDER, List.of(TopicType.LIGHT));

        while (true) {
            LightSensorEvent evento =
                (LightSensorEvent) connection.receiveEvent();

            boolean ativo = evento.getValue() < LIMITE_LUZ;

            AreaLightingOrderEvent ordem =
                new AreaLightingOrderEvent(area, ativo);

            connection.sendEvent(ordem);
        }
    }
}
package iscot.client;

import java.io.IOException;

import java.util.List;
import iscot.enums.TopicType;
import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.events.GroundMoistureSensorEvent;
import iscot.events.AreaIrrigationOrderEvent;

public class IrrigationDecider {

    private static final double LIMITE_HUMIDADE = 30.0;

    public static void main(String[] args)
            throws IOException, ClassNotFoundException {

        if (args.length != 3) {
            System.err.println("Invalid arguments!");
            return;
        }

        Areas area = Areas.valueOf(args[2]);

        ClientConnection connection = new ClientConnection(
            args[0], Integer.parseInt(args[1]), area, Type.DECIDER, List.of(TopicType.GROUND_MOISTURE));

        while (true) {
            GroundMoistureSensorEvent evento =
                (GroundMoistureSensorEvent) connection.receiveEvent();

            boolean ativo = evento.getValue() < LIMITE_HUMIDADE;

            AreaIrrigationOrderEvent ordem =
                new AreaIrrigationOrderEvent(area, ativo);

            connection.sendEvent(ordem);
        }
    }
}
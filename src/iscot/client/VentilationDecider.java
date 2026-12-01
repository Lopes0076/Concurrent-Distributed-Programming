package iscot.client;

import java.util.List;
import iscot.enums.TopicType;
import java.io.IOException;
import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.events.HumiditySensorEvent;
import iscot.events.AreaVentilationOrderEvent;

public class VentilationDecider {

    private static final double LIMITE_HUMIDADE = 70.0;

    public static void main(String[] args)
            throws IOException, ClassNotFoundException {

        if (args.length != 3) {
            System.err.println("Invalid arguments!");
            return;
        }

        Areas area = Areas.valueOf(args[2]);

        ClientConnection connection = new ClientConnection(
                args[0], Integer.parseInt(args[1]),
                area, Type.DECIDER, List.of(TopicType.HUMIDITY));

        while (true) {

            HumiditySensorEvent evento =
                    (HumiditySensorEvent) connection.receiveEvent();

            boolean ativo = evento.getValue() > LIMITE_HUMIDADE;

            AreaVentilationOrderEvent ordem =
                    new AreaVentilationOrderEvent(area, ativo);

            connection.sendEvent(ordem);
        }
    }
}
package iscot.events;

import java.util.List;
import iscot.enums.Areas;
import iscot.enums.Type;
import iscot.enums.TopicType;

public class RegistrationEvent extends Event {

    private Type type;
      private List<TopicType> subscricoes;

    public RegistrationEvent(Areas area, Type type, List<TopicType> subscricoes) {
        super(area);
        this.type = type;
        this.subscricoes = subscricoes;
    }

    public Type getType() {
        return type;
    }

    public List<TopicType> getSubscricoes() {
        return subscricoes;
    }
}
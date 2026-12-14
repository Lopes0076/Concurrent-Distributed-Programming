package iscot.events;

import iscot.enums.TopicType;
import iscot.enums.Areas;

public abstract class HighLevelOrderEvent extends Event {

    private boolean active;

    public HighLevelOrderEvent(Areas area, boolean active) {
        super(area);
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }

    public abstract TopicType getTopicType();
}
package iscot.events;

import iscot.enums.Areas;

public class HighLevelOrderEvent extends Event {

    private boolean active;

    public HighLevelOrderEvent(Areas area, boolean active) {
        super(area);
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }
}
package iscot.events;

import iscot.enums.Areas;

public class HighlevelEvent extends Event {

    private boolean active;

    public HighlevelEvent(Areas area, boolean active) {
        super(area);
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }
}
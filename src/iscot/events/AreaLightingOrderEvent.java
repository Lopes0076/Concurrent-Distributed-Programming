package iscot.events;

import iscot.enums.Areas;

public class AreaLightingOrderEvent extends HighLevelOrderEvent {

    public AreaLightingOrderEvent(Areas area, boolean active) {
        super(area, active);
    }
}
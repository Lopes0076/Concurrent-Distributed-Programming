package iscot.events;

import iscot.enums.TopicType;
import iscot.enums.Areas;

public class AreaIrrigationOrderEvent extends HighLevelOrderEvent {

    public AreaIrrigationOrderEvent(Areas area, boolean active) {
        super(area, active);
    }

    @Override
    public TopicType getTopicType() {
        return TopicType.IRRIGATION_ORDER;
    }
}
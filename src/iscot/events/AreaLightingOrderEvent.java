package iscot.events;
import iscot.enums.TopicType;
import iscot.enums.Areas;

public class AreaLightingOrderEvent extends HighLevelOrderEvent {

    public AreaLightingOrderEvent(Areas area, boolean active) {
        super(area, active);
    }

    @Override
    public TopicType getTopicType() {   
        return TopicType.LIGHTING_ORDER;
    }
}
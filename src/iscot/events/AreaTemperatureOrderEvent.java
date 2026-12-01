package iscot.events;

import iscot.enums.Areas;
import iscot.enums.AirConditioningMode;
import iscot.enums.TopicType;

public class AreaTemperatureOrderEvent extends HighLevelOrderEvent {

    private double targetTemperature;
    private AirConditioningMode modo;

    public AreaTemperatureOrderEvent(
            Areas area,
            boolean active,
            double targetTemperature,
            AirConditioningMode modo) {

        super(area, active);
        this.targetTemperature = targetTemperature;
        this.modo = modo;
    }

    @Override
    public TopicType getTopicType() {
        return TopicType.TEMPERATURE_ORDER;
    }

    public double getTargetTemperature() {
        return targetTemperature;
    }

    public AirConditioningMode getModo() {
        return modo;
    }
}
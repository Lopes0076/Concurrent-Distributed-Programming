package iscot.events;

import iscot.enums.Areas;

public class AreaTemperatureOrderEvent extends HighLevelOrderEvent {

    private double targetTemperature;

    public AreaTemperatureOrderEvent(
            Areas area,
            boolean active,
            double targetTemperature) {

        super(area, active);
        this.targetTemperature = targetTemperature;
    }

    public double getTargetTemperature() {
        return targetTemperature;
    }
}
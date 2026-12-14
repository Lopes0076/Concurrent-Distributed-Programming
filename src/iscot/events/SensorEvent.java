package iscot.events;

import iscot.enums.TopicType;
import iscot.enums.Areas;

public abstract class SensorEvent extends Event {

    private double value;

    public SensorEvent(Areas area, double value) {
        super(area);
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Área: " + getArea() + " | Valor: " + getValue();
    }

    public abstract TopicType getTopicType();
}
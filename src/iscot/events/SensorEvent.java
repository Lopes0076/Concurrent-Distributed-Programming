package iscot.events;

import iscot.enums.Areas;

public class SensorEvent extends Event {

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
}
package iscot.events;
import iscot.enums.Areas;
public abstract class Event {
    
    private Areas area;
    
    public Event(Areas area) {
        this.area=area;
    }
    
    public Areas getArea() {
        return area;
    }
}

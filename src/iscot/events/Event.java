package iscot.events;
import iscot.enums.Areas;
import java.io.Serializable;
public abstract class Event implements Serializable {
    
    private Areas area;
    
    public Event(Areas area) {
        this.area=area;
    }
    
    public Areas getArea() {
        return area;
    }
}

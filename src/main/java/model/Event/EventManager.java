package main.java.model.Event;

import java.util.ArrayList;
import java.util.List;

public class EventManager {

    List<Event> eventlist;

    public EventManager(){
        this.eventlist=new ArrayList<>();
    }

    void addEvent(Event event){
        this.eventlist.add(event);
    }
    void removeEvent(Event event){
        this.eventlist.remove(event);
    }
    void updateAllEvents(long currenttime){
        
        

        
    }
    
    
}

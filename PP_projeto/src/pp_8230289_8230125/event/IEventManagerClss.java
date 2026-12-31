
package pp_8230289_8230125.event;

import com.ppstudios.footballmanager.api.contracts.event.IEvent;
import com.ppstudios.footballmanager.api.contracts.event.IEventManager;
import com.ppstudios.footballmanager.api.contracts.event.IGoalEvent;

/*
* Nome: Pedro Miguel Gonçalves Soares
* Número: 8230289
* Turma: LEI1T3
*
* Nome: Pedro Miguel Oliveira
* Número: 8230125
* Turma: LEI1T
*/

/**
 * Manages all the events that occurred in a football match.
 */
public class IEventManagerClss implements IEventManager {

    private static final int INITIAL_SIZE_OF_EVENTS = 5;
    private static final int DOUBLE_CAPACITY_OF_EVENTS = 2;
    
    private IEvent[] events;
    private int eventCount;
    private int eventTam;
    
    /**
     * Constructs a new Event Manager with the capacity and array.
     */
    public IEventManagerClss() {
        
        this.eventTam = INITIAL_SIZE_OF_EVENTS;
        this.eventCount = 0;
        this.events = new IEvent[eventTam];
    }
    
    /**
     * Expands the array's capacity by doubling its current size.
     * This method is used when the number of events reaches the capacity.
     */
    private void expandEventsMemory() {
        
        eventTam *= DOUBLE_CAPACITY_OF_EVENTS;
        IEvent[] tempEvents = new IEvent[eventTam];
        
        for(int i = 0; i < eventCount; i++) {
            tempEvents[i] = events[i];
        }
        events = tempEvents;
    }
    
    /**
     * Adds a new event to the manager.
     * @param ievent The event to be added
     * @throws IllegalArgumentException if the event is null
     * @throws IllegalStateException if the event already exists
     */
    @Override
    public void addEvent(IEvent ievent) {
        
        if (ievent == null) {
            throw new IllegalArgumentException("The event is null");
        }
        
        if (eventCount >= eventTam) {
            expandEventsMemory();
        }
        
        for (int i = 0; i < eventCount; i++) {
            if (events[i].equals(ievent)) {
                throw new IllegalStateException("The event is already stored");
            }
        }
        events[eventCount++] = ievent;
    }

    /**
     * Gets a shallow copy of the events.
     * @return An array containing all added events
     */
    @Override
    public IEvent[] getEvents() {
        
        IEvent[] shallowCopyEvents = new IEvent[eventCount];
        
        for (int i = 0; i < eventCount; i++) {
            shallowCopyEvents[i] = events[i];
        }
        return shallowCopyEvents;
    }

    /**
     * Returns the total number of events.
     * @return The count of events
     */
    @Override
    public int getEventCount() {
        return this.eventCount;
    }  
    
    /**
     * Resets the events.
     */
    public void clearEvents() {
        this.eventTam = INITIAL_SIZE_OF_EVENTS;
        this.eventCount = 0;
        this.events = new IEvent[eventTam];
    }
    
    public int getCountlByTypeEvent(Class typeEvent) {
        
        if(typeEvent == null) {
            throw new IllegalArgumentException("That type of event doesn't exist.");
        }
        int countTypeEvent = 0;
        
        for(int i = 0; i < eventCount; i++) {
            
             if(typeEvent.isInstance(events[i])) {
                        
                countTypeEvent++;
            } 
        }   
        
        return countTypeEvent;
    }
}

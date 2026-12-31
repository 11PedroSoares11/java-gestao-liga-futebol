
package pp_8230289_8230125.event;

import com.ppstudios.footballmanager.api.contracts.event.IEvent;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONObject;

/*
* Nome: Pedro Miguel Gonçalves Soares
* Número: 8230289
* Turma: LEI1T3
*
* Nome: Pedro Miguel Oliveira
* Número: 8230125
* Turma: LEI1T4
*/

/**
 * Represents the football event that occurs during a match.
 */
public class IEventClss implements IEvent {

    private final int minute;
    private final String description;
    private final IClub club;

    /**
     * Constructs a new event.
     * @param minute      The minute that the event occurred
     * @param description A description of that event
     * @param club        The club associated with the event
     */
    public IEventClss(int minute, String description, IClub club) {
        this.minute = minute;
        this.description = description;
        this.club = club;
    }

    /**
     * Gets the club associated with the event.
     * @return The club related to this event
     */
    public IClub getClubOfEvent() {
        return this.club;
    }

    /**
     * Gets the description of the event.
     * @return A sentence describing the event
     */
    @Override
    public String getDescription() {
        return this.description;
    }

    /**
     * Gets the minute when the event occurred.
     * @return The minute of the match in which the event occurred
     */
    @Override
    public int getMinute() {
        return this.minute;
    }

    /**
     * Exports the events data to a JSON file.
     * @throws IOException If an I/O error occurs during file writing.
     */
    @Override
    public void exportToJson() throws IOException {
        
        JSONObject event = new JSONObject();
        
        event.put("minute", minute);
        event.put("description", description);
        event.put("club", club);
        
        try(FileWriter file = new FileWriter(minute + "minEvent.json")) {
            file.write(event.toString(2));
        }
    } 
}

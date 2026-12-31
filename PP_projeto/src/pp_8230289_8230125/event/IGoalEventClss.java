
package pp_8230289_8230125.event;

import com.ppstudios.footballmanager.api.contracts.event.IGoalEvent;
import com.ppstudios.footballmanager.api.contracts.player.IPlayer;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import java.io.IOException;
import org.json.JSONObject;
import java.io.FileWriter;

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
 * Represents a goal event in a football match.
 */
public class IGoalEventClss extends IEventClss implements IGoalEvent {
    
    private final IPlayer player;

    /**
     * Constructs a new goal event.
     * @param player The player who scored the goal
     * @param minute The minute the goal was scored
     * @param club The club the player belongs to
     */
    public IGoalEventClss(IPlayer player, int minute, IClub club) {
        super(minute, minute + " min - GOAL!!! What a shoot by " + player.getName(), club);
        this.player = player;
    }

    /**
     * Returns the player who scored the goal.
     * @return The player who scored
     */
    @Override
    public IPlayer getPlayer() {
        return this.player;
    }

    /**
     * Exports the goal event data to a JSON file.
     * @throws IOException If an I/O error occurs during file writing.
     */
    @Override
    public void exportToJson() throws IOException {
  
        JSONObject goalEvent = new JSONObject();
        
        goalEvent.put("player", player.getName());
 
        try(FileWriter file = new FileWriter(player.getName() + "Goal.json")) {
            file.write(goalEvent.toString(2));
        }
    }
}

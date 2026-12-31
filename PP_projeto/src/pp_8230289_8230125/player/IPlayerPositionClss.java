
package pp_8230289_8230125.player;

import com.ppstudios.footballmanager.api.contracts.player.IPlayerPosition;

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
 * Represents the position of a player on the field.
 */
public class IPlayerPositionClss implements IPlayerPosition{
    
    private String description;
    
    /**
     * Constructs a new player position with a given position description.
     * @param description A string with the player's position.
     */
    public IPlayerPositionClss(String description){
        this.description = description;
    }
    
    /**
     * Gets the player's position description.
     * @return The description of the player player.
     */
    @Override
    public String getDescription() {
        return this.description;
    }  
}

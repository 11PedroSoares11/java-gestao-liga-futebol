
package pp_8230289_8230125.team;

import com.ppstudios.footballmanager.api.contracts.team.IPlayerSelector;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import com.ppstudios.footballmanager.api.contracts.player.IPlayerPosition;
import com.ppstudios.footballmanager.api.contracts.player.IPlayer;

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
 * This class is responsible for selecting a player from a club based on a specified position.
 */
public class IPlayerSelectorClss implements IPlayerSelector {

    /**
     * Selects a player from the given club and specified position.
     * @param club     The club from which the player should be selected.
     * @param position The target position of the player.
     * @return A player who plays in the specified position.
     * @throws IllegalArgumentException If the club is null.
     * @throws IllegalArgumentException If the position is null.
     * @throws IllegalStateException If the club has no players.
     * @throws IllegalStateException If no player matches the given position.
     */
    @Override
    public IPlayer selectPlayer(IClub club, IPlayerPosition position) {
        
        if(club == null) {
            throw new IllegalArgumentException("O clube não existe.");
        }
        
        if(position == null) {
            throw new IllegalArgumentException("A posição não existe.");
        }

        IPlayer[] players = club.getPlayers();
        String specifiedPosition = position.getDescription();

        if(players.length == 0) {
            throw new IllegalStateException("A equipa não possui jogadores.");
        }

        for(IPlayer player : players) {
            if(player.getPosition().getDescription().equalsIgnoreCase(specifiedPosition)) {
                return player;
            }
        }
        throw new IllegalStateException("Nenhum jogador encontrado para a posição: " + specifiedPosition);
    }
}

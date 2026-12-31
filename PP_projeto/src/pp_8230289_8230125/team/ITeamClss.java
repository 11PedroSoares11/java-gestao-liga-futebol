
package pp_8230289_8230125.team;

import com.ppstudios.footballmanager.api.contracts.player.IPlayer;
import com.ppstudios.footballmanager.api.contracts.player.IPlayerPosition;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import com.ppstudios.footballmanager.api.contracts.team.IFormation;
import com.ppstudios.footballmanager.api.contracts.team.ITeam;
import java.io.IOException;
import pp_8230289_8230125.player.IPlayerClss;
import org.json.JSONObject;
import java.io.FileWriter;
import org.json.JSONArray;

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
 * Represents a football team associated with a specific club, players and formation.
 * A team is made up by the starting eleven players and their tactical formation.
 */
public class ITeamClss implements ITeam {
    
    private static final int MAX_PLAYERS = 11;
    
    private IClub club;
    private IPlayer[] players;
    private int playersCount;
    private IFormation formation;

    /**
     * Constructs a new team for a given club and formation.
     * @param club The club to which the team belongs.
     */
    public ITeamClss(IClub club) {
        
        this.club = club;
        this.players = new IPlayer[MAX_PLAYERS]; 
        this.playersCount = 0;
        this.formation = defineFormation();
        defineTeamStarters();
    }

    /**
     * Adds a player to the team.
     * @param player The player to add to the team.
     * @throws IllegalArgumentException If the player is null.
     * @throws IllegalStateException If the formation is not set.
     * @throws IllegalStateException If the team is full.
     * @throws IllegalStateException If the position is already filled in the formation.
     * @throws IllegalStateException If the player is already in the team.
     */
    @Override
    public void addPlayer(IPlayer player) {
        
        if(player == null) {
            throw new IllegalArgumentException("The player is null");
        }

        if(formation == null) {
            throw new IllegalStateException("No formation is set");
        }

        if(playersCount >= MAX_PLAYERS) {
            throw new IllegalStateException("The team is full");
        }

        for(int i = 0; i < playersCount; i++) {
            
            if(players[i].equals(player)) {
                throw new IllegalStateException("The player is already in the team");
            }
        }
        
        if (!isValidPositionForFormation(player.getPosition())) {
            throw new IllegalStateException("the player's position is already filled in the formation");
        }
        players[playersCount++] = player;
    }

    /**
     * Returns the club associated with the team.
     * @return The club.
     */
    @Override
    public IClub getClub() {
        return this.club;
    }

    /**
     * Returns the formation used by the team.
     * @return The formation.
     */
    @Override
    public IFormation getFormation() {
        return this.formation;
    }

    /**
     * Returns a shallow copy of the players of the team .
     * @return Array of players in the team.
     */
    @Override
    public IPlayer[] getPlayers() {
        
        IPlayer[] shallowCopyPlayers = new IPlayer[playersCount];
        
        for(int i = 0; i < playersCount; i++) {
            shallowCopyPlayers[i] = players[i];
        }
        return shallowCopyPlayers;
    }

    /**
     * Counts how many players in the team in a specified position.
     * @param position The position to count.
     * @return Number of players with that position.
     */
    @Override
    public int getPositionCount(IPlayerPosition position) {
        
        int count = 0;
        
        for(IPlayer player : players) {
            
            if(player != null && player.getPosition().equals(position)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average strength of the team based on its players.
     * @return The average strength, or 0 if no players exist.
     */
    @Override
    public int getTeamStrength() {

        int total = 0;
        int count = 0;

        for(int i = 0; i < playersCount; i++) {
            IPlayerClss player = (IPlayerClss)players[i];
            total += player.getPlayerStrenght();
            count++;
        }

        if(count == 0) {
            return 0;
        }

        return total / count;
    }

    /**
     * Checks if adding a player of a position is valid according to the team formation.
     * @param position The position to validate.
     * @return True if the position can still be filled, false otherwise.
     */
    @Override
    public boolean isValidPositionForFormation(IPlayerPosition position) {
        
        if(formation == null || position == null) {
            return false;
        }
        if(formation.getDisplayName().split("-").length != 3) {
            return false;
        }
        
        int[] formation = parseIntFormation();

        int maxAllowedForFormation = 0;

        if(position.getDescription().equals("Goalkeeper")) {
            maxAllowedForFormation = 1;
        } else if (position.getDescription().equals("Defender")) {
            maxAllowedForFormation = formation[0];
        } else if (position.getDescription().equals("Midfielder")) {
            maxAllowedForFormation = formation[1];
        } else if (position.getDescription().equals("Forward")) {
            maxAllowedForFormation = formation[2];
        } else {
            return false;
        }
        int currentCountPosition = getPositionCount(position);

        if(currentCountPosition < maxAllowedForFormation) {
            return true;
        } else {
            return false;
        }
    }
    
    /**
     * Parses the formation string into an integer array.
     * @return An array of integers representing defenders, midfielders, and forwards.
     */
    private int[] parseIntFormation(){
        
        String[] numFormation = formation.getDisplayName().split("-");
        
        int[] formationInt = new int[] {Integer.parseInt(numFormation[0]), Integer.parseInt(numFormation[1]), Integer.parseInt(numFormation[2])};

        return formationInt;
    }

    /**
     * Sets a new formation for the team.
     * @param formation The new formation.
     * @throws IllegalArgumentException If the formation is null.
     */
    @Override
    public void setFormation(IFormation formation) {
        
        if(formation == null) {
            throw new IllegalArgumentException("A formação não existe");
        }
        this.formation = formation;
    }   
    
    public IPlayer setCountToZero() throws IOException {
        return this.players[4] ;
    }
    /**
     * Exports the team data to a JSON file.
     * @throws IOException If an I/O error occurs during file writing.
     */
    @Override
    public void exportToJson() throws IOException {

        JSONObject team = new JSONObject();
        JSONArray teamPlayers = new JSONArray();
        JSONObject formationJson = new JSONObject();
        
        for (int i = 0; i < playersCount; i++) {
            IPlayer player = players[i];

            JSONObject teamPlayer = new JSONObject();

            teamPlayer.put("name", player.getName());
            teamPlayer.put("birthDate", player.getBirthDate());
            teamPlayer.put("nationality", player.getNationality());
            teamPlayer.put("basePosition", player.getPosition().getDescription());
            teamPlayer.put("photo", player.getPhoto());
            teamPlayer.put("number", player.getNumber());

            teamPlayers.put(teamPlayer);
        }

        team.put("Club code", club.getCode());
        team.put("formation", formationJson);
        team.put("formationName", formation.getDisplayName());
        team.put("squad", teamPlayers);

        try (FileWriter file = new FileWriter(club.getName() + "Team.json")) {
            file.write(team.toString(2));
        } 
    } 
    
    /**
     * Automatically defines a formation for the team based on the available players in the club.
     * @return A valid formation.
     * @throws IllegalStateException If there is no goalkeeper.
     * @throws IllegalStateException If there is not enough players to form a valid formation.
     */
    public IFormation defineFormation() {
        
        IPlayer[] players = club.getPlayers();
        int gk = 0, def = 0, mid = 0, fwd = 0;

        for (IPlayer player : players) {
            String pos = player.getPosition().getDescription();
            if (pos.equalsIgnoreCase("Goalkeeper")) gk++;
            else if (pos.equalsIgnoreCase("Defender")) def++;
            else if (pos.equalsIgnoreCase("Midfielder")) mid++;
            else if (pos.equalsIgnoreCase("Forward")) fwd++;
        }

        if (gk == 0) throw new IllegalStateException("No goalkeeper available.");

        String[] formations = {
            "4-4-2", "4-3-3", "3-5-2", "5-3-2", "3-4-3",
            "4-5-1", "5-4-1", "4-2-4", "3-6-1", "5-2-3"
        };

        for (String formationStr : formations) {
            
            String[] parts = formationStr.split("-");
            int reqDef = Integer.parseInt(parts[0]);
            int reqMid = Integer.parseInt(parts[1]);
            int reqFwd = Integer.parseInt(parts[2]);

            if (def >= reqDef && mid >= reqMid && fwd >= reqFwd) {
                return new IFormationClss(formationStr);
            }
        }

        throw new IllegalStateException("Not enough players for any valid formation.");
    }
    
    /**
     * Selects the starting eleven players for the team based on the defined formation and available players in the club.
     */
    public void defineTeamStarters() {
        
        IPlayer[] clubPlayers = club.getPlayers();

        for (int i = 0; i < clubPlayers.length && playersCount < MAX_PLAYERS; i++) {
            
            IPlayer player = clubPlayers[i];

            if (isValidPositionForFormation(player.getPosition())) {
                addPlayer(player);
            }
        }
    }
}

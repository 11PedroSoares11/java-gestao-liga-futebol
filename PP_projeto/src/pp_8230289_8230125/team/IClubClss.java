
package pp_8230289_8230125.team;

import com.ppstudios.footballmanager.api.contracts.team.IClub;
import com.ppstudios.footballmanager.api.contracts.player.IPlayer;
import com.ppstudios.footballmanager.api.contracts.player.IPlayerPosition;
import com.ppstudios.footballmanager.api.contracts.team.IPlayerSelector;
import java.io.IOException;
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
 * Represents a football club, including information such as name, country, foundation year, logo, country, stadium and the players.
 * A club manages all their information and respective players.
 */
public class IClubClss implements IClub {
    
    private static final int MAX_PLAYERS = 23;
    
    private String code;
    private String country;
    private int foundedYear;
    private String logo;
    private String name;
    private String stadiumName;
    private IPlayer[] players;
    private int playerCount;

    /**
    * Constructs a new club to a given league.
    * @param code         The unique code representing the club, such as "FCP", "SLB" or "SCP.
    * @param country      The country in which the club is situated.
    * @param foundedYear  The year the club was founded.
    * @param logo         A path to the club's logo image.
    * @param name         The name of the club.
    * @param stadiumName  The name of the club's stadium.
    */
    public IClubClss(String code, String country, int foundedYear, String logo, String name, String stadiumName) {
        
        this.code = code;
        this.country = country;
        this.foundedYear = foundedYear;
        this.logo = logo;
        this.name = name;
        this.stadiumName = stadiumName;
        this.players = new IPlayer[MAX_PLAYERS];
        this.playerCount = 0;
    }

    /**
    * Adds a player to the club.
    * @param player The player to be added.
    * @throws IllegalStateException If the club is full.
    * @throws IllegalArgumentException If the player is null.
    * @throws IllegalArgumentException If the player is already in the club.
    */
    @Override
    public void addPlayer(IPlayer player) {
        
        if(playerCount >= MAX_PLAYERS) {
            throw new IllegalStateException("O clube atingiu a capacidade máxima de jogadores, impossibilitando a inscrição de novos jogadores");
        }
        if(player == null) {
            throw new IllegalArgumentException("Jogador não existe");
        }
        if(isPlayer(player)) {
            throw new IllegalArgumentException("Jogador já está no clube");
        }
        players[playerCount++] = player;
    }

    /**
     * Gets the code of the club.
     * @return The club code.
     */
    @Override
    public String getCode() {
        return this.code;
    }

    /**
     * Gets the country where the club is located.
     * @return The country name.
     */
    @Override
    public String getCountry() {
        return this.country;
    }

    /**
     * Gets the year the club was founded.
     * @return The founding year.
     */
    @Override
    public int getFoundedYear() {
        return this.foundedYear;
    }

    /**
     * Gets the path to the club's logo.
     * @return The logo path.
     */
    @Override
    public String getLogo() {
        return this.logo;
    }

    /**
     * Gets the name of the club.
     * @return The club name.
     */
    @Override
    public String getName() {
        return this.name;
    }

    /**
     * Gets the total number of players in the club.
     * @return The number of players.
     */
    @Override
    public int getPlayerCount() {
        return this.playerCount;
    }

    /**
     * Returns a shallow copy of the players of the club.
     * @return Array of  players.
     */
    @Override
    public IPlayer[] getPlayers() {
        
        IPlayer[] shallowCopyPlayers = new IPlayer[playerCount];
        
        for(int i = 0; i < playerCount; i++) {
            shallowCopyPlayers[i] = players[i];
        }
        return shallowCopyPlayers;
    }

    /**
     * Gets the name of the stadium of the club.
     * @return The stadium name.
     */
    @Override
    public String getStadiumName() {
        return this.stadiumName;
    }

    /**
     * Checks if a player belongs to the club.
     * @param player The player to check.
     * @return True if the player is in the club, false otherwise.
     * @throws IllegalArgumentException If player is null.
     */
    @Override
    public boolean isPlayer(IPlayer player) {
        
        if(player == null) {
            throw new IllegalArgumentException("Jogador não existe");
        }
        
        for (int i = 0; i < playerCount; i++) {
            if (players[i].equals(player)) {
                return true;
            }
        }
        return false;
    }

    /**
    * Checks if the club has at least one goalkeeper in the squad.
    * @return true if the squad contains a player with "Goalkeeper" position, false otherwise.
    */
    private boolean hasGoalkeepers() {
        
        for(IPlayer player : players) {
            
            if(player.getPosition().getDescription().equalsIgnoreCase("Goalkeeper")) {
                return true;
            }
        }
        return false;
    }
    
    /**
    * Checks if the club has at least one defender in the squad.
    * @return true if the squad contains a player with "Defender" position, false otherwise.
    */
    private boolean hasDefenders() {
        
        for(IPlayer player : players) {
            
            if(player.getPosition().getDescription().equalsIgnoreCase("Defender")) {
                return true;
            }
        }
        return false;
    }
    
    /**
    * Checks if the club has at least one midfielder in the squad.
    * @return true if the squad contains a player with "Midfielder" position, false otherwise.
    */
    private boolean hasMidfielders() {
        
        for(IPlayer player : players) {
            
            if(player.getPosition().getDescription().equalsIgnoreCase("Midfielder")) {
                return true;
            }
        }
        return false;
    }
    
    /**
    * Checks if the club has at least one forward in the squad.
    * @return true if the squad contains a player with "Forward" position, false otherwise.
    */
    private boolean hasFowards() {
        
        for(IPlayer player : players) {
            
            if(player.getPosition().getDescription().equalsIgnoreCase("Foward")) {
                return true;
            }
        }
        return false;
    }
    
    /**
    * Validates the club.
    * @return True if the club is valid, false otherwise.
    * @throws IllegalStateException If the club has no players.
    * @throws IllegalStateException If the club has no goalkeeper.
    * @throws IllegalStateException If the club has no players in a specific position.
    * @throws IllegalStateException If the club dont have at least 16 players.
    */
    @Override
    public boolean isValid() {
        
        if(playerCount == 0) {
            throw new IllegalStateException("O clube não tem jogadores");
        }
        if(playerCount < 16) {
            throw new IllegalStateException("O clube deve ter pelo menos 16 jogadores");
        }
        if(!hasGoalkeepers()) {
            throw new IllegalStateException("O clube não tem guarda-redes");
        }
        if(!hasDefenders() || !hasMidfielders() || !hasFowards()) {
            throw new IllegalStateException("O clube não tem jogadores para todas as posições especificas");
        }
        
        return true;
    }

    /**
    * Removes a player from the club.
    * @param player The player to remove.
    * @throws IllegalArgumentException If the player is not in the club.
    * @throws IllegalArgumentException If the player is null.
    */
    @Override
    public void removePlayer(IPlayer player) {
        
        if(player == null) {
            throw new IllegalArgumentException("Jogador não existe");
        }
        if(!isPlayer(player)) {
            throw new IllegalArgumentException("O jogador não pertence ao clube");
        }
    
        for(int i = 0; i < playerCount; i++) {
            
            if(players[i].equals(player)) {
                
                for(int j = i; j < playerCount - 1; j++) {
                    players[j] = players[j + 1];
                }
                players[--playerCount] = null;
                return;
            }
        }
    }

    /**
    * Selects a player based on their position or relevance.
    * @param selector The selector to use for selecting the player.
    * @param position The position to filter players by.
    * @return A Player object selected based on the specified position.
    * @throws IllegalArgumentException If the position is null.
    * @throws IllegalStateException If there are no player for the specified position.
    * @throws IllegalStateException If the club is empty.
    */
    @Override
    public IPlayer selectPlayer(IPlayerSelector selector, IPlayerPosition position) {
        
        if(position == null) {
            throw new IllegalArgumentException("A posição não existe");
        }

        if(playerCount == 0) {
            throw new IllegalStateException("O clube não possui jogadores");
        }

        IPlayer selected = selector.selectPlayer(this, position);
        
        if(selected == null) {
            throw new IllegalStateException("Nenhum jogador encontrado para essa posição especifica");
        }
        return selected;
    }

    /**
     * Exports the club data to a JSON file.
     * @throws IOException If an I/O error occurs during file writing.
     */
    @Override
    public void exportToJson() throws IOException {
        
        JSONObject club = new JSONObject();
        JSONArray clubPlayers = new JSONArray();
        
        for (int i = 0; i < playerCount; i++) {
            IPlayer clubPlayer = players[i];

            JSONObject teamPlayer = new JSONObject();
            
            teamPlayer.put("name", clubPlayer.getName());
            teamPlayer.put("birthDate", clubPlayer.getBirthDate());
            teamPlayer.put("nationality", clubPlayer.getNationality());
            teamPlayer.put("basePosition", clubPlayer.getPosition().getDescription());
            teamPlayer.put("photo", clubPlayer.getPhoto());
            teamPlayer.put("number", clubPlayer.getNumber());

            clubPlayers.put(teamPlayer);
        }
        
        club.put("name", this.name);
        club.put("country", this.country);
        club.put("founded year", this.foundedYear);
        club.put("code", this.code);
        club.put("stadium name", this.stadiumName);
        club.put("squad", clubPlayers);
        
        try(FileWriter file = new FileWriter(name + "Club.json")) {
            file.write(club.toString(2));
        }
    }
}

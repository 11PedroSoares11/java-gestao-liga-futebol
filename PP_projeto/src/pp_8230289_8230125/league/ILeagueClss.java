package pp_8230289_8230125.league;

import com.ppstudios.footballmanager.api.contracts.league.ILeague;
import com.ppstudios.footballmanager.api.contracts.league.ISeason;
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
 * Class representing a League association.
 */
public class ILeagueClss implements ILeague{

    private static final int MAX_SEASONS = 11;
    
    private String name;
    private ISeason[] season;
    private int seasonsCount;
    private int currentSeason;

    /**
     * Constructs a new League with a given name.
     * @param name The name of the league
     */
    public ILeagueClss(String name){
        this.name = name;
        this.season = new ISeason[MAX_SEASONS];
        this.seasonsCount = 0;
        this.currentSeason = 0;
    }
    
    /**
     * Checks if a season already exists in the league.
     * @param team The season to check
     * @return true if the season already exists, false otherwise
     */
    public boolean findEqualSeason(ISeason team){
        for(ISeason team1 : season){
            if(team1 == team ){
                return true;
            }
        }
        return false;
    }

    /**
     * Increases the size to allow more seasons.
     */
    private void raise_seasons() {
        ISeason[] temp = new ISeason[this.seasonsCount + 1];
        
        for (int i = 0; i < this.seasonsCount; i++) {
            temp[i] = this.season[i];
        }
        
        this.season = temp;
    }
    
    /**
     * Returns the name of the league.
     * @return The league name
     */
    @Override
    public String getName() {
        return this.name;
    }

    /**
     * Returns a shallow copy of all seasons in the league.
     * @return All the seasons
     * @throws IllegalStateException if no seasons exist
     */
    @Override
    public ISeason[] getSeasons() {
        if(season[0] == null){
            throw new IllegalStateException("There is no seasons in the League.");
        }
            ISeason[] shallowCopySeasons = new ISeason[seasonsCount];

            for(int i = 0; i < seasonsCount; i++) {
                shallowCopySeasons[i] = season[i];
            }
            return shallowCopySeasons;
    }

    /**
     * Adds a new season to the league.
     * @param is The season to add
     * @return true if the season was added
     * @throws IllegalArgumentException if the season is null
     * @throws IllegalArgumentException if the season already exists
     */
    @Override
    public boolean createSeason(ISeason is) {
        if(is == null){
            throw new IllegalArgumentException("Season is null.");
        }
        if(findEqualSeason(is) == true){
            throw new IllegalArgumentException("Season already exists.");
        }
        
        if(this.season.length == this.seasonsCount){
            this.raise_seasons();
        }
        
        this.season[this.seasonsCount] = is;
        this.seasonsCount++;
        
        return true;
    }

    /**
     * Removes the season for a given year.
     * @param i The year of the season to remove
     * @return The removed season
     * @throws IllegalStateException if the season doesn't exist
     */
    @Override
    public ISeason removeSeason(int i) {
        if (this.seasonsCount == 0) {
            System.out.println("There is no seasons to eliminate!");
        }
        
        ISeason tempSeason = this.getSeason(i); 
        
        for (int index = this.currentSeason; index < this.seasonsCount - 1; index++) {
            this.season[index] = this.season[index + 1];
        }
        this.season[--this.seasonsCount] = null;
        this.currentSeason = 0;
        
        return tempSeason;
    }

    /**
     * Gets a specific season by year.
     * @param i The year of the season
     * @return The season
     * @throws IllegalStateException if the season is not in the league
     */
    @Override
    public ISeason getSeason(int i) {
        for (int index = 0; index < this.seasonsCount; index++) {
            if (this.season[index].getYear() == i) {
                this.currentSeason = index;
                return this.season[index];
            }
        }
        
        throw new IllegalStateException("This season is not in the league.");
    }

    /**
     * Exports the league data to a JSON file.
     * @throws IOException If an I/O error occurs during file writing.
     */
    @Override
    public void exportToJson() throws IOException {
        
        JSONObject league = new JSONObject();
        JSONArray leagueSeasons = new JSONArray();
        
        for(ISeason leagueSeason : season) {
            if (leagueSeason == null) continue;
            
            JSONObject season = new JSONObject();
            JSONArray classification = new JSONArray();
            
            for(int i = 0; i < 3; i++) {
                
                classification.put((i + 1) + "ªplace: " + leagueSeason.getLeagueStandings()[i].getTeam().getClub().getName() + "with" + leagueSeason.getLeagueStandings()[i].getPoints() + "points");
            }        
            season.put("season", leagueSeason.getYear());
            season.put("number of rounds", leagueSeason.getMaxRounds());
            season.put("classification", classification); 
            
            leagueSeasons.put(season);
        }
        league.put("league name", name);
        league.put("league seasons", leagueSeasons);
        
        try(FileWriter file = new FileWriter(name + "League.json")) {
            file.write(league.toString(2));
        }
    }
}

package pp_8230289_8230125.league;

import com.ppstudios.footballmanager.api.contracts.league.ISchedule;
import com.ppstudios.footballmanager.api.contracts.match.IMatch;
import com.ppstudios.footballmanager.api.contracts.team.ITeam;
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
* Turma: LEI1T
*/

/**
 * Manages a football season's schedule, including all rounds and matches.
 */
public class IScheduleClss implements ISchedule {

    private IMatch[][] schedule;
    private int numRounds;
    private int numMatchesForRound;
    private int currentRound;
    private String seasonName;
    /**
     * Constructs a schedule with a given number of rounds and matches.
     * @param numRounds Number of rounds in the schedule.
     * @param numMatchesForRound Number of matches in each round.
     */
    public IScheduleClss(String seasonName, int numRounds, int numMatchesForRound) {
        
        this.schedule = new IMatch[numRounds][numMatchesForRound];
        this.numRounds = numRounds;
        this.numMatchesForRound = numMatchesForRound;
        this.currentRound = 0;
    }
  
    public void setMatches(int round, IMatch[] matches){
        if(round < 0 || round < currentRound || matches == null){
            throw new IllegalStateException("The round or the matches is invalid");
        }
        
        schedule[round] = matches;
        this.currentRound++;
    }
    
    /**
     * Returns the matches scheduled for a specific round.
     * @param numRound The round number.
     * @return Matches for the given round.
     * @throws IllegalStateException If the schedule is uninitialized
     * @throws IllegalStateException If the round is invalid
     * @throws IllegalStateException If the schedule matches are not set
     */
    @Override
    public IMatch[] getMatchesForRound(int numRound) {
        
        if (schedule == null) {
            throw new IllegalStateException("The schedule isn't initialized");
        }

        if (numRound < 0 || numRound >= numRounds) {
            throw new IllegalArgumentException("Invalid round number");
        }

        IMatch[] matchesForRound = schedule[numRound];

        if (matchesForRound == null || matchesForRound.length == 0 || matchesForRound[0] == null) {
            throw new IllegalStateException("Matches for this round are not set");
        }

        return matchesForRound;
    }

    /**
     * Returns all matches that a given team played.
     * @param iteam The team.
     * @return Matches involving the specified team.
     * @throws IllegalArgumentException If the team is null.
     * @throws IllegalStateException If the schedule is uninitialized.
     */
    @Override
    public IMatch[] getMatchesForTeam(ITeam iteam) {
        
        if(iteam == null) {
            throw new IllegalArgumentException("The team is null");
        }
        
        if(schedule == null) {
            throw new IllegalStateException("The schedule isn't initialized");
        }
        
        IMatch[] matchesForTeam = new IMatch[numRounds];
        int cont = 0;

        for(int i = 0; i < numRounds; i++) {
            
            for(int j = 0; j < numMatchesForRound; j++) {
                
                if(schedule[i][j] != null && (schedule[i][j].getHomeTeam().equals(iteam) || schedule[i][j].getAwayTeam().equals(iteam))) {
                    matchesForTeam[cont++] = schedule[i][j];
                }
            }
        }
        return matchesForTeam;      
    }

    /**
     * Returns the number of rounds in the schedule.
     * @return Number of rounds.
     */
    @Override
    public int getNumberOfRounds() {
        return currentRound;
    }

    /**
     * Returns all matches in the schedule.
     * @return Array of all matches.
     */
    @Override
    public IMatch[] getAllMatches() {
        
        IMatch[] shallowCopyAllMatches = new IMatch[numRounds * numMatchesForRound];
        int cont = 0;
        
        for(int i = 0; i < numRounds; i++) {
            
            for(int j = 0; j < numMatchesForRound; j++) {
                shallowCopyAllMatches[cont++] = schedule[i][j];
            }
        }
        return shallowCopyAllMatches;
    }

    /**
     * Sets a team for a specific round.
     * @param iteam The team to set.
     * @param numRound The round in which the team should be set.
     * @throws IllegalArgumentException If the team is null.
     * @throws IllegalStateException If the round is invalid.
     * @throws IllegalStateException If the schedule is uninitialized.
     * @throws IllegalStateException If the matches are not set for this round.
     */
    @Override
    public void setTeam(ITeam iteam, int numRound) {
        
        if(iteam == null) {
            throw new IllegalArgumentException("The team is null");
        }
        if(numRound < 0 || numRound > numRounds) {
            throw new IllegalStateException("The round isn't valid");
        }
        if(schedule == null) {
            throw new IllegalStateException("The schedule isn't initialized");
        }
        
        for(int i = 0; i < schedule[numRound].length; i++) {
            
            if(schedule[numRound][i].getAwayTeam() == null || schedule[numRound][i].getHomeTeam() == null) {
                schedule[numRound][i].setTeam(iteam);
            } 
        }
    }

    /**
     * Exports the schedule data to a JSON file.
     * @throws IOException If an I/O error occurs during file writing.
     */
    @Override
    public void exportToJson() throws IOException {
        
        JSONObject seasonSchedule = new JSONObject();
        JSONArray seasonRounds = new JSONArray();
        
        for(int i = 0; i < numRounds; i++) {
            
            JSONArray matches = new JSONArray();
            
            for(int j = 0; j < numMatchesForRound; j++) {
                
                JSONObject match = new JSONObject();
                
                match.put("home club", schedule[i][j].getHomeClub().getName());
                match.put("away club", schedule[i][j].getAwayClub().getName());
                match.put("winner", schedule[i][j].getWinner());
                
                matches.put(match);
            }
            JSONObject round = new JSONObject();
            round.put("round", i + 1);
            round.put("matches", matches);
            
            seasonRounds.put(round);
        }
        seasonSchedule.put("schedule", seasonRounds);
        
        try(FileWriter file = new FileWriter(seasonName+"SeasonSchedule.json")) {
            file.write(seasonSchedule.toString(2));
        }
    }
}
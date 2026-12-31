package pp_8230289_8230125.league;

import com.ppstudios.footballmanager.api.contracts.event.IGoalEvent;
import com.ppstudios.footballmanager.api.contracts.league.ISchedule;
import com.ppstudios.footballmanager.api.contracts.league.ISeason;
import com.ppstudios.footballmanager.api.contracts.league.IStanding;
import com.ppstudios.footballmanager.api.contracts.match.IMatch;
import com.ppstudios.footballmanager.api.contracts.simulation.MatchSimulatorStrategy;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import com.ppstudios.footballmanager.api.contracts.team.ITeam;
import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;
import pp_8230289_8230125.match.IMatchClss;
import pp_8230289_8230125.team.ITeamClss;

/*
* Nome: Pedro Miguel Gonçalves Soares
* Número: 8230289
* Turma: LEI1T3
*
* Nome: Pedro Miguel Vaz Oliveira
* Número: 8230125
* Turma: LEI1T4
*/

/**
 * This class represents a football season. It manages the clubs,
 * matches, standings, schedules, and simulation of games.
 */
public class ISeasonClss implements ISeason{
    
    private static final int MAX_CLUBS = 18;
    
    
    private int year;
    private IClub[] clubs;
    private IMatchClss[] matches;
    private IScheduleClss schedule;
    private IStanding[] standings;
    private MatchSimulatorStrategy  matchSimulatorStrategy;
    private int clubCount;
    private String name;
    private int currentRound;
    private int maxRounds;
    private int maxMatches;
    private int matchesCount;
    
    /**
     * Constructs a new season for a given year.
     * @param year The year of the season.
     */
    public ISeasonClss(String name, int year, int maxRounds){
        this.name = name;
        this.year = year;
        this.clubs = new IClub[MAX_CLUBS];
        this.clubCount = 0;
        this.currentRound = 0;
        this.matchesCount = 0;
    }
    
    /**
     * Checks if a given club is already in of the season's club list.
     * @param iclub The club to search for.
     * @return True if the club exists in the season, false otherwise.
     */

    public boolean findClub(IClub iclub) {
        
        for(IClub iclub1 : clubs) {
            
            if(iclub1 == iclub ) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Sets current roundto the season.
     * @param round to set.
     */
    public void setCurrentRound(int round){
        this.currentRound = round;
    }
    
    /**
     * Returns the position of a given club in the season's club list.
     * @param iclub The club to locate.
     * @return The position of the club, or -1 if not found.
     */
    public int getPositionOfClub(IClub iclub) {
        
        int i = 0;
        
        for(IClub iclub1 : clubs) {
            
            i++;
            if(iclub1 == iclub ) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Gets all matches from a specific round of the season.
     * @param roundToFind The round number.
     * @return The matches corresponding to the given round.
     */
    public IMatch[] getMatchesByRound(int roundToFind) {
        
        int count = 0;
        
        for(IMatch match : matches) {
            
            if(match != null && match.getRound() == roundToFind) {
                
                count++;
            }
        }

        IMatch[] roundMatches = new IMatch[count];
        int index = 0;

        for(IMatch match : matches) {
            
            if(match != null && match.getRound() == roundToFind) {
                
                roundMatches[index++] = match;
            }
        }
        return roundMatches;
    }
    
    /**
     * Gets the year associated with the season.
     * @return The year of the season.
     */
    @Override
    public int getYear() {
        return this.year;
    }

    /**
     * Adds a club to the current season and initializes its standing and updates maximum rounds/matches.
     * @param iclub The club to be added.
     * @return True if the club was successfully added.
     * @throws IllegalStateException If the club is null, already added, or the season is full.
     * @throws IllegalStateException If the club already added.
     * @throws IllegalStateException If the season is full.
     */
    @Override
    public boolean addClub(IClub iclub) {
        
        if (iclub == null) {
            throw new IllegalStateException("Club is null.");
        }
        if (findClub(iclub)) {
            throw new IllegalStateException("Club is already in Season.");
        }
        if (this.clubCount == this.MAX_CLUBS) {
            throw new IllegalStateException("Season is full.");
        }

        this.clubs[this.clubCount] = iclub;

        if (this.standings == null) {
            this.standings = new IStanding[MAX_CLUBS]; 
        }
        ITeam team = new ITeamClss(iclub);
        this.standings[this.clubCount] = new IStandingClss(team);

        this.clubCount++;

        this.maxRounds = (this.clubCount - 1) * 2;
        this.maxMatches = this.clubCount * (this.clubCount - 1);

        return true;
    }

    /**
    * Removes a club from the season
    * @param iclub The club to remove.
    * @return True if the club was successfully removed.
    * @throws IllegalStateException If the club is null.
    * @throws IllegalStateException If the club is not in the season.
    */
    @Override
    public boolean removeClub(IClub iclub) {
        if(iclub == null){
            throw new IllegalStateException("Club is null.");
        }
        if(findClub(iclub) == false){
            throw new IllegalStateException("Club is not in Season.");
        }
        
        int currentclub = getPositionOfClub(iclub);
        
        for (int index = currentclub; index < this.clubCount - 1; index++) {
            this.clubs[index] = this.clubs[index + 1];
        }
        this.clubs[--this.clubCount] = null;
        
        this.maxRounds = (this.clubCount -1) * 2;
        this.maxMatches = this.clubCount * (this.clubCount - 1);
        
        return true;
    }

    /**
    * Generates the full schedule of the season(Each club plays against every other club twice (home and away)).
    * @throws IllegalStateException If the schedule has already been generated.
    * @throws IllegalStateException If there are less than two clubs.
    */
    @Override
    public void generateSchedule() {
        if (this.matches != null) {
            throw new IllegalStateException("Schedule already generated.");
        }

        if (this.clubCount < 2) {
            throw new IllegalStateException("At least two clubs are needed to generate the schedule.");
        }

        this.maxRounds = (this.clubCount - 1) * 2;
        this.maxMatches = this.clubCount * (this.clubCount - 1);

        this.matches = new IMatchClss[this.maxMatches];
        this.schedule = new IScheduleClss(this.name, this.maxRounds, this.clubCount / 2);

        int numRounds = this.clubCount - 1;
        int totalRounds = numRounds * 2;
        int matchesPerRound = this.clubCount / 2;

        int matchIndex = 0;

        IClub[] rotated = new IClub[clubCount];
        for (int i = 0; i < clubCount; i++) {
            rotated[i] = this.clubs[i];
        }

        for (int round = 0; round < totalRounds; round++) {
            IMatch[] roundMatches = new IMatch[matchesPerRound];

            for (int i = 0; i < matchesPerRound; i++) {
                IClub home, away;

                if (round < numRounds) {
                    home = rotated[i];
                    away = rotated[clubCount - 1 - i];
                } else {
                    away = rotated[i];
                    home = rotated[clubCount - 1 - i];
                }

                if (home == null || away == null) {
                    System.err.println("Erro: Jogo inválido na ronda " + round + " com equipa null.");
                    continue;
                }

                IMatchClss match = new IMatchClss(home, away, round, this);
                this.matches[matchIndex++] = match;
                roundMatches[i] = match;
            }

            this.schedule.setMatches(round, roundMatches);

            IClub last = rotated[clubCount - 1];
            for (int i = clubCount - 1; i > 1; i--) {
                rotated[i] = rotated[i - 1];
            }
            rotated[1] = last;
        }

        this.maxRounds = totalRounds;
        this.matchesCount = matchIndex;
    }

    /**
    * Returns all matches of the season.
    * @return An all the matches.
    * @throws IllegalStateException If matches are not initialized.
    */
    @Override
    public IMatch[] getMatches() {
        
        if(this.matches == null) {
            throw new IllegalStateException("Matches is null.");
        }
        return this.matches;
    }

    /**
    * Returns the matches for a specific round.
    * @param i The round number.
    * @return The matches in the specified round.
    * @throws IllegalStateException If matches are not initialized.
    */
    @Override
    public IMatch[] getMatches(int i) {
        
        if(this.matches == null) {
            throw new IllegalStateException("Matches is null.");
        }
        return this.getMatchesByRound(i);
    }

    /**
    * Simulates all matches in the current round and updates the standings based on the results.
    * @throws IllegalStateException If the season is complete.
    * @throws IllegalStateException If the round is invalid.
    * @throws IllegalStateException If the simulator is not defined.
    */
    @Override
    public void simulateRound() {
        
        if(this.currentRound >= this.maxRounds) {
            
            throw new IllegalStateException("There are no more rounds to simulate.");
        }
        if(isSeasonComplete() == true) {
            throw new IllegalStateException("Cant simulate Season because it has already ended.");
        }
        
        IMatch[] matches = schedule.getMatchesForRound(currentRound);
        
        for(IMatch match : matches) {
            
            if(match.isPlayed() == false) {
                
                if(matchSimulatorStrategy == null) {
                    throw new IllegalStateException("Match Simulator is not defined.");
                }
                matchSimulatorStrategy.simulate(match);
                updateStandings(match);
            }
        }
        this.currentRound++;
    }

    /**
    * Simulates the season.
    * @throws IllegalStateException If the season has already ended.
    */
    @Override
    public void simulateSeason() {
        
        if(isSeasonComplete() == false) {
            
            for(int i = this.currentRound; i < this.maxRounds ;i++) {
                
                simulateRound();
            }
        }
        else {
            throw new IllegalStateException("Cant simulate Season because it has already ended.");
        }
    }

    /**
    * Returns the current round number.
    * @return The current round.
    */
    @Override
    public int getCurrentRound() {
        return this.currentRound;
    }

    /**
    * Checks if all matches in the season have been played.
    * @return True if the season is complete, false otherwise.
    */
    @Override
    public boolean isSeasonComplete() {
        
        for(IMatch match : matches) {
            
            if(!match.isPlayed()) {
                return false;
            }
        }
        return true;
    }

    /**
    * Resets the season.
    * @throws RuntimeException If an error occurs during the reset process.
    */
    @Override
    public void resetSeason() {
        
        try{
            if(this.matches != null && this.clubs != null) {
                
                for(int i = 0; i < this.matches.length; i++) {
                    
                    this.matches[i].setUnplayed();
                    
                    for(int j = 0; j < matches[i].getEventCount(); j++) {
                        
                        matches[i].getEvents()[j] = null;
                    }
                }
            }
  
            for(IStanding standing : this.standings) {
                
                if(standing != null) {
                    ((IStandingClss)standing).resetStandings();
                }    
            }
          
            this.matches = null;
            this.matchesCount = 0;
            this.currentRound = 0;
            this.schedule = null;
            
            generateSchedule();
            
        }catch (Exception e) {
            throw new RuntimeException("There was an error trying to reset the season: " + e.getMessage());
        }
    }

    /**
    * Displays the result of the match.
    * @param imatch The match to display.
    * @return A string with the final score and winner/draw information.
    */
    @Override
    public String displayMatchResult(IMatch imatch) {
        
        if(imatch.isPlayed()) {
            String homeClub = imatch.getHomeClub().getName();
            String awayClub = imatch.getAwayClub().getName();

            int homeGoals = imatch.getTotalByEvent(IGoalEvent.class, imatch.getHomeClub());
            int awayGoals = imatch.getTotalByEvent(IGoalEvent.class, imatch.getAwayClub());

            String scoreLine = "\nFinal Score: " + homeClub + "  " + homeGoals + " - " + awayGoals + "  " + awayClub;

            ITeam winnerTeam = imatch.getWinner();
            String whoWon;
            
            if(winnerTeam == null) {
                
                whoWon = "Match ended in a draw.";
            } else if(winnerTeam.getClub().getName().equalsIgnoreCase(homeClub)) {
                
                whoWon = "Winner: " + homeClub;
            } else {
                whoWon = "Winner: " + awayClub;
            }
            
            return scoreLine + "\n" + whoWon;
        }
        return "The game between " + imatch.getHomeClub().getName() + " and " + imatch.getAwayClub().getName() + " did not happen!";
    }

    /**
    * Sets the match simulation strategy to be used for this season.
    * @param mss The match simulation strategy.
    */
    @Override
    public void setMatchSimulator(MatchSimulatorStrategy mss) {
        this.matchSimulatorStrategy = mss;    
    }

    /**
    * Returns the current season standings.
    * @return the standings.
    */
    @Override
    public IStanding[] getLeagueStandings() {
         
        return this.standings;
    }

    /**
    * Returns the schedule for this season.
    * @return The season schedule.
    */
    @Override
    public ISchedule getSchedule() {
        return this.schedule;    
    }

    /**
    * Returns the number of points awarded for a win.
    * @return Points for a win.
    */
    @Override
    public int getPointsPerWin() {
        return 3;
    }

    /**
    * Returns the number of points awarded for a draw.
    * @return Points for a draw.
    */
    @Override
    public int getPointsPerDraw() {
        return 1;
    }

    /**
    * Returns the number of points awarded for a loss.
    * @return Points for a loss.
    */
    @Override
    public int getPointsPerLoss() {
        return 0;
    }

    /**
    * Returns the name of the season.
    * @return Season name.
    */
    @Override
    public String getName() {
        return this.name;
    }

    /**
    * Returns the maximum number of clubs allowed in this season.
    * @return Maximum number of clubs.
    */
    @Override
    public int getMaxTeams() {
        return this.MAX_CLUBS;
    }

    /**
    * Returns the maximum number of rounds in the season.
    * @return Maximum number of rounds.
    */
    @Override
    public int getMaxRounds() {
        return this.maxRounds;
    }

    /**
    * Returns the current number of matches in the season.
    * @return Total matches created.
    */
    @Override
    public int getCurrentMatches() {
        return this.matches.length;
    }

    /**
    * Returns the number of teams in the season.
    * @return Current number of teams.
    */
    @Override
    public int getNumberOfCurrentTeams() {
        return this.clubCount;
    }

    /**
    * Gets the clubs participating in the season.
    * @return The clubs in the season.
    * @throws IllegalStateException If clubs are not initialized.
    */
    @Override
    public IClub[] getCurrentClubs() {
        
        if(this.clubs == null) {
            throw new IllegalStateException("Clubs is null.");
        }
        return this.clubs;
    }
    
    /**
    * Advances to the next round if all matches in the current round have been played.
    */
    public void advanceRoundIfComplete() {
        
        if(currentRound < maxRounds) {
            
            IMatch[] roundMatches = getMatchesByRound(currentRound);
            boolean roundPlayed = true;
            
            for(IMatch match : roundMatches) {
                
                if(!match.isPlayed()) {
                    roundPlayed = false;
                    break;
                }
            }
            if(roundPlayed) {
                currentRound++;
            }
        }
    }
    
    /**
    * Updates the league standings based on the result of a given match.
    * @param match The match used to update standings.
    */
    private void updateStandings(IMatch match) {
        
        ITeam homeTeam = match.getHomeTeam();
        int homeGoals = match.getTotalByEvent(IGoalEvent.class, match.getHomeClub());
        IStanding homeStanding = findStandingForTeam(homeTeam);

        ITeam awayTeam = match.getAwayTeam();
        int awayGoals = match.getTotalByEvent(IGoalEvent.class, match.getAwayClub());
        IStanding awayStanding = findStandingForTeam(awayTeam);
          
        ((IStandingClss) homeStanding).addGoalsScored(homeGoals);
        ((IStandingClss) homeStanding).addGoalsConceded(awayGoals);
        ((IStandingClss) awayStanding).addGoalsScored(awayGoals);
        ((IStandingClss) awayStanding).addGoalsConceded(homeGoals);

        if(homeGoals > awayGoals) {
            
            homeStanding.addWin(3);
            awayStanding.addLoss(0);
        } else if(awayGoals > homeGoals) {
            
            awayStanding.addWin(3);
            homeStanding.addLoss(0);
        } else {
            homeStanding.addDraw(1);
            awayStanding.addDraw(1);
        }
    }

    /**
    * Finds and returns the standing for a given team.
    * @param team The team to find the standing.
    * @return The standing associated with the team.
    * @throws IllegalArgumentException If the standing is not found for the team.
    */
    private IStanding findStandingForTeam(ITeam team) {
        
        for(IStanding standing : standings) {
            
            if(standing != null && standing.getTeam().getClub().equals(team.getClub())) {
                return standing;
            }
        }
        throw new IllegalArgumentException("Standing not found for team: " + team.getClub().getName());
    }
    
    /**
    * Orders the league standings by points and then by goals scored(if was teams with the same points).
    * @param unorderedStandings The standings to be ordered.
    * @return Thestandings ordered.
    */
    private IStanding[] orderStandings(IStanding[] unorderedStandings) {
        
        int totalStandings = unorderedStandings.length;

        for(int i = 0; i < totalStandings - 1; i++) {
            
            for(int j = 0; j < totalStandings - i - 1; j++) {
                
                IStanding current = unorderedStandings[j];
                IStanding next = unorderedStandings[j + 1];

                if(current == null || next == null) {
                    continue;
                }
                boolean shouldSwap = false;

                if(current.getPoints() < next.getPoints()) {
                    
                    shouldSwap = true;
                } else if(current.getPoints() == next.getPoints()) {
                    
                    if(current.getGoalScored() < next.getGoalScored()) {
                        shouldSwap = true;
                    }
                }
                if(shouldSwap) {
                    IStanding temp = unorderedStandings[j];
                    unorderedStandings[j] = unorderedStandings[j + 1];
                    unorderedStandings[j + 1] = temp;
                }
            }
        }
        return unorderedStandings;
    }

    /**
    * Prints the league standings.
    */
    public void printStandings() {
        
        this.standings = orderStandings(this.standings);

        System.out.println("\n===== League Standings =====");
        
        for(int position = 0; position < standings.length; position++) {
            
            IStanding standing = standings[position];
            
            if(standing == null) {
                continue;
            }
            String clubName = standing.getTeam().getClub().getName();
            System.out.println(
                (position + 1) + ". " + clubName + 
                " | Points: " + standing.getPoints() +
                " Wins: " + standing.getWins() + 
                " Draws: " + standing.getDraws() + 
                " Losses: " + standing.getLosses() + 
                " Goals Scored: " + standing.getGoalScored() + 
                " Goals Conceded: " + standing.getGoalsConceded()
            );
        }
    }

    /**
    * Exports the season data to a JSON file.
    * @throws IOException If an I/O error occurs during file writing.
    */
    @Override
    public void exportToJson() throws IOException {
        
        JSONObject seasonJson = new JSONObject();
        seasonJson.put("name", this.name);
        seasonJson.put("year", this.year);
        seasonJson.put("maxRounds", this.maxRounds);
        seasonJson.put("currentRound", this.currentRound);
    
        JSONArray seasonClubs = new JSONArray();
        
        for(IClub club : this.clubs) {
            if (club == null) continue;
            
            JSONObject seasonClub = new JSONObject();
            seasonClub.put("name", club.getName());
            seasonClub.put("code", club.getCode());
            seasonClub.put("country", club.getCountry());
            seasonClub.put("founded", club.getFoundedYear());
            seasonClub.put("code", club.getCode());
            seasonClub.put("stadium", club.getStadiumName());
            seasonClub.put("logo", club.getLogo());
            
            seasonClubs.put(seasonClub);
        }
        
        JSONArray seasonMatches = new JSONArray();
        for(IMatch match : matches) {
            if(match != null) {
                JSONObject matchJson = new JSONObject();
                matchJson.put("round", match.getRound());
                matchJson.put("homeClub", match.getHomeClub().getName());
                matchJson.put("awayClub", match.getAwayClub().getName());
                matchJson.put("played", match.isPlayed());

                if(match.isPlayed()) {
                    int homeGoals = match.getTotalByEvent(IGoalEvent.class, match.getHomeClub());
                    int awayGoals = match.getTotalByEvent(IGoalEvent.class, match.getAwayClub());
                    matchJson.put("homeGoals", homeGoals);
                    matchJson.put("awayGoals", awayGoals);
                }
                seasonMatches.put(matchJson);
            }
        }
        seasonJson.put("matches", seasonMatches);
        
        JSONArray standingsArray = new JSONArray();

        for (IStanding standing : this.standings) {
            if (standing == null) continue;

            JSONObject standingJson = new JSONObject();
            standingJson.put("club", standing.getTeam().getClub().getName());
            standingJson.put("points", standing.getPoints());
            standingJson.put("wins", standing.getWins());
            standingJson.put("draws", standing.getDraws());
            standingJson.put("losses", standing.getLosses());
            standingJson.put("goalsScored", standing.getGoalScored());
            standingJson.put("goalsConceded", standing.getGoalsConceded());
            standingJson.put("goalDifference", standing.getGoalScored() - standing.getGoalsConceded());

            standingsArray.put(standingJson);
        }
        seasonJson.put("standings", standingsArray);

        try(FileWriter file = new FileWriter(this.year + "_" + this.name + "_Season.json")) {
            file.write(seasonJson.toString(2)); 
        }
    }
}

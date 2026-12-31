package pp_8230289_8230125.match;

import com.ppstudios.footballmanager.api.contracts.event.IEvent;
import com.ppstudios.footballmanager.api.contracts.event.IEventManager;
import com.ppstudios.footballmanager.api.contracts.event.IGoalEvent;
import com.ppstudios.footballmanager.api.contracts.league.ISeason;
import com.ppstudios.footballmanager.api.contracts.match.IMatch;
import com.ppstudios.footballmanager.api.contracts.player.IPlayer;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import com.ppstudios.footballmanager.api.contracts.team.ITeam;
import java.io.FileWriter;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;
import pp_8230289_8230125.event.IEventClss;
import pp_8230289_8230125.event.IEventManagerClss;
import pp_8230289_8230125.league.ISeasonClss;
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
 * Represents a football match between two clubs.
 * This class implements the IMatch interface and manages the teams and events of a football match.
 */
public class IMatchClss implements IMatch {

    private static final int INICIAL_SIZE_OF_EVENTS = 5;
    private final IClub homeClub;
    private final IClub awayClub;
    private ISeason currentSeason;
    private ITeam homeTeam;
    private ITeam awayTeam;
    private int round;
    private boolean matchOver;
    private final IEventManager eventManager = new IEventManagerClss();
    
    /**
     * Constructor to create a match between two clubs.
     * @param homeClub Home club
     * @param awayClub Away club
     * @param round Round number
     * @param currentSeason Season the match belongs to
     */
    public IMatchClss(IClub homeClub, IClub awayClub, int round, ISeason currentSeason) {
        
        this.currentSeason = currentSeason;
        this.homeClub = homeClub;
        this.awayClub = awayClub;
        this.round = round;
        
        this.homeTeam = new ITeamClss(homeClub);
        this.awayTeam = new ITeamClss(awayClub);
    }

    /**
     * Gets the home club of the match.
     * @return The home club of the round.
     */
    @Override
    public IClub getHomeClub() {
        return this.homeClub;
    }

    /**
     * Gets the away club of the match.
     * @return The away club of the round.
     */
    @Override
    public IClub getAwayClub() {
        return this.awayClub;
    }

    /**
     * Gets if the match is played.
     * @return 1 if the match is played, 0 otherwise.
     */
    @Override
    public boolean isPlayed() {
       return this.matchOver;
    }

    /**
     * Gets the home team of the match.
     * @return The home team of the round.
     */
    @Override
    public ITeam getHomeTeam() {
        return this.homeTeam;
    }

    /**
     * Gets the away team of the match.
     * @return The away team of the round.
     */
    @Override
    public ITeam getAwayTeam() {
      return this.awayTeam;
    }

    /**
     * Sets the match as played.
     */
    @Override
    public void setPlayed() {
       this.matchOver = true;
    }
    
    /**
     * Sets the match as unplayed.
     */
    public void setUnplayed() {
        
        this.matchOver = false;
        ((IEventManagerClss)this.eventManager).clearEvents();
    }

    /**
     * Returns the total number of events of a given type of a club.
     * @param type  The type of the event 
     * @param iclub The club for which events are counted
     * @throws IllegalArgumentException if type or club are null
     * @return Total number of events
     */
    @Override
    public int getTotalByEvent(Class type, IClub iclub) {
       if (type == null || iclub == null) {
            throw new IllegalArgumentException("Parameters are not valid.");
        }
        int count = 0;
        IEvent[] events = eventManager.getEvents();
        for (int i = 0; i < events.length; i++) {
            IEvent event = events[i];
            if (type.isInstance(event)) {
                if (event instanceof IEvent) {
                    IEventClss event1 = (IEventClss) event;
                    if (event1.getClubOfEvent().equals(iclub)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Validates the match to secure both teams are set, different, and both exist in the current season.
     * @return True if the match is valid, otherwise false
     */
    @Override
    public boolean isValid() {
       if(homeTeam != null && awayTeam != null && !homeTeam.getClub().equals(awayTeam.getClub()) && homeTeam.getFormation() != null && awayTeam.getFormation() != null){
           if (((ISeasonClss) currentSeason).findClub(homeTeam.getClub()) == true && ((ISeasonClss) currentSeason).findClub(awayTeam.getClub()) == true) {
                return true;
            }
       }
       return false;
    }

    /**
     * Returns the winning team of the match.
     * @throws IllegalArgumentException if the match is not over or its a draw.
     * @return The winning team
     */
    @Override
    public ITeam getWinner() {
        if (!matchOver){
            throw new IllegalArgumentException("Match is not over.");
        }

        int homeGoals = getTotalByEvent(IGoalEvent.class, homeClub);
        int awayGoals = getTotalByEvent(IGoalEvent.class, awayClub);

        if (homeGoals > awayGoals) {
            return this.homeTeam;
        } else if (awayGoals > homeGoals) {
            return this.awayTeam;
        } else {
            return null;
        }
    }

    /**
     * Gets the round of the match.
     * @return The number of the round.
     */
    @Override
    public int getRound() {
        return this.round;
    }

    /**
     * Sets a team to the match.
     * @throws IllegalArgumentException if the team is null
     * @throws IllegalArgumentException The match is over
     * @throws IllegalArgumentException if there is already an Home Team
     * @throws IllegalArgumentException if the Home Team and Away Team are already full
     * @throws IllegalArgumentException if the club of the team is not valid
     * @param iteam Team to assign to the match
     */
    @Override
    public void setTeam(ITeam iteam) {
        if (iteam == null) {
            throw new IllegalArgumentException("Team is null.");
        }
        if (matchOver == true) {
            throw new IllegalStateException("The match is Over.");
        }

        if (iteam.getClub().equals(homeClub)) {
            if (homeTeam != null) {
                throw new IllegalStateException("There is already an Home Team.");
            }
            homeTeam = iteam;
        } else if (iteam.getClub().equals(awayClub)) {
            if (awayTeam != null) {
                throw new IllegalStateException("The Home Team and Away Team are already full.");
            }
            awayTeam = iteam;
        } else {
            throw new IllegalStateException("The club of the team is not valid.");
        }
    }

    /**
     * Exports the match data to a JSON file.
     * @throws IOException If an I/O error occurs during file writing.
     */
    @Override
    public void exportToJson() throws IOException {

        JSONObject match = new JSONObject();
        JSONArray matchEvents = new JSONArray();

        match.put("homeClub", homeClub.getName());
        match.put("awayClub", awayClub.getName());
        match.put("round", round);
        match.put("matchOver", matchOver);

        for (int i = 0; i < eventManager.getEventCount(); i++) {

            IEvent event = eventManager.getEvents()[i];
            JSONObject matchEvent = new JSONObject();

            matchEvent.put("minute", event.getMinute());
            matchEvent.put("description", event.getDescription());

            matchEvents.put(matchEvent);
        }

        match.put("events", matchEvents);

        try (FileWriter file = new FileWriter("match_round_" + round + ".json")) {
            file.write(match.toString(2));
        }
    }

    /**
     * Adds an event to the match.
     * @param ievent Event to add
     */
    @Override
    public void addEvent(IEvent ievent) {
        this.eventManager.addEvent(ievent);
    }

    /**
     * Returns the list of events in the match.
     * @return Array of events
     */
    @Override
    public IEvent[] getEvents() {
        return this.eventManager.getEvents();
    }

    /**
     * Returns the total number of events in the match.
     * @return Number of events
     */
    @Override
    public int getEventCount() {
        return this.eventManager.getEventCount();
    }
}
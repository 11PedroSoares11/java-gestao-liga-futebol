package pp_8230289_8230125.league;

import com.ppstudios.footballmanager.api.contracts.league.IStanding;
import com.ppstudios.footballmanager.api.contracts.team.ITeam;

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
 * Stores and manages the standings of a football team.
 */
public class IStandingClss implements IStanding {

    private ITeam team;
    private int points;
    private int wins;
    private int draws;
    private int losses;
    private int goalsScored;
    private int goalsConceded;

    /**
     * Constructs a new standing for a given team with initial values set to zero.
     * @param team the team associated with the standings
     */
    public IStandingClss(ITeam team) {
        
        this.team = team;
        this.points = 0;
        this.wins = 0;
        this.draws = 0;
        this.losses = 0;
        this.goalsScored = 0;
        this.goalsConceded = 0;
    }
    
    /**
     * Returns the team associated with this standing.
     * @return the team associated
     * @throws IllegalStateException if the team is not initialized
     */
    @Override
    public ITeam getTeam() {
        
        if(team == null) {
            throw new IllegalStateException("The team isn't initialized");
        }
        
        return this.team;
    }

    /**
     * Returns the number of points of the team.
     * @return the number of points
     * @throws IllegalStateException if the points are zero (not initialized)
     */
    @Override
    public int getPoints() {
        
        if(points < 0) {
            throw new IllegalStateException("The points aren't initialized");
        }
        return this.points;
    }

    /**
     * Adds points to the team’s total.
     * @param i number of points to add
     * @throws IllegalArgumentException if the points are negative
     */
    @Override
    public void addPoints(int i) {
        
        if(i < 0) {
            throw new IllegalArgumentException("Points cannot be negative");
        }
        this.points += i;
    }
    
    /**
     * Resets the season standings
     */
    public void resetStandings() {
        
        this.points = 0;
        this.wins = 0;
        this.draws = 0;
        this.losses = 0;
        this.goalsScored = 0;
        this.goalsConceded = 0;
    }

    /**
     * Records a win and adds the points.
     * @param i number of points awarded for the win
     */
    @Override
    public void addWin(int i) {
        points += i;
        wins++;
    }
   

    /**
     * Records a draw and adds the points.
     * @param i number of points awarded for the draw
     */
    @Override
    public void addDraw(int i) {
        points += i;
        draws++;
    }

    /**
     * Records a loss and adds the points.
     * @param i number of points awarded for the loss
     */
    @Override
    public void addLoss(int i) {
        points += i;
        losses++;
    }
    
    /**
     * Add goals to the number of goals scored by the team.
     * @param goals scored to add
     */
    public void addGoalsScored(int goals) {
        this.goalsScored += goals;
    }

    /**
     * Add goals to the number of goals conceded by the team.
     * @param goals conceded to add
     */
    public void addGoalsConceded(int goals) {
        this.goalsConceded += goals;
    }

    /**
     * Returns the number of wins.
     * @return number of wins
     */
    @Override
    public int getWins() {
        return this.wins;
    }

    /**
     * Returns the number of draws.
     * @return number of draws
     */
    @Override
    public int getDraws() {
        return this.draws;
    }

    /**
     * Returns the number of losses.
     * @return number of losses
     */
    @Override
    public int getLosses() {
        return this.losses;
    }

    /**
     * Returns the total number of matches played.
     * @return total matches played
     */
    @Override
    public int getTotalMatches() {
        return this.wins + this.draws + this.losses;
    }

    /**
     * Returns the total number of goals scored by the team.
     * @return goals scored
     */
    @Override
    public int getGoalScored() {
        return this.goalsScored;
    }

    /**
     * Returns the total number of goals conceded by the team.
     * @return goals conceded
     */
    @Override
    public int getGoalsConceded() {
        return this.goalsConceded;
    }

    /**
     * Returns the goal difference (goals scored - goals conceded).
     * @return goal difference
     */
    @Override
    public int getGoalDifference() {
        return this.goalsScored - this.goalsConceded;
    }
}
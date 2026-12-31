
package pp_8230289_8230125.simulation;

import com.ppstudios.footballmanager.api.contracts.event.IEvent;
import com.ppstudios.footballmanager.api.contracts.match.IMatch;
import com.ppstudios.footballmanager.api.contracts.player.IPlayer;
import com.ppstudios.footballmanager.api.contracts.simulation.MatchSimulatorStrategy;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import com.ppstudios.footballmanager.api.contracts.team.ITeam;
import java.util.Random;
import pp_8230289_8230125.event.IEventClss;
import pp_8230289_8230125.event.IGoalEventClss;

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
 * Class responsible for simulating a football match between two teams, generating random events such as goals, passes, fouls, shots, and goal kicks
 * based on predefined probabilities and player attributes.
 */
public class IMatchSimulatorStrategyClss implements MatchSimulatorStrategy {

    private static final String LINE_SEPARATION = "-------------------------------------------------------------------------\n";
    private static final double EVENT_CHANCE = 11;
    private static final int FOUL_CHANCE = 25;
    private static final int SHOT_CHANCE = 25;
    private static final int PASS_CHANCE = 25;
    private static final int SUCCESSFUL_GOALKICK_CHANCE = 50;
    private static final int GOALKEEPER_SAVE_CHANCE = 20;
    private static final int RED_CARD_CHANCE = 5;
    private static final String MATCH_INTRODUCTION_DESCRIPTION = "The atmosphere is electric, with fans buzzing in anticipation across the stadium.\n" + 
                                                                 "A crucial game ahead as both teams look to secure important points in the league standings.\n" +
                                                                 "The referee checks his watch. Players take their positions. We are seconds away from this exciting and intense match today.\n" + 
                                                                 "The referee blows the whistle, and the game is on!\n";
    private static final String FOUL_DESCRIPTION = " min - Foul committed by ";
    private static final String RED_CARD_DESCRIPTION = " min - Red card for ";
    private static final String PASS_DESCRIPTION = " min - Pass made by ";
    private static final String FAILED_PASS_DESCRIPTION = " min - Failed pass by ";
    private static final String FAILED_SHOT_DESCRIPTION = " min - Failed shot of ";
    private static final String SUCCESS_GOALKICK_DESCRIPTION = " min - Successful goal kick by the team ";
    private static final String FAILED_GOALKICK_DESCRIPTION = " min - Goal kick missed by the team ";

    Random random = new Random();
    
    /**
     * Simulates a 90-minute football match between two teams.
     * Generates events such as goals, fouls, passes, shots, and goal kicks based on random chance and player attributes.
     * @param imatch The match to be simulated.
     */
    @Override
    public void simulate(IMatch imatch) {
        
        ITeam homeTeam = imatch.getHomeTeam();
        ITeam awayTeam = imatch.getAwayTeam();
        int homeGoals = 0;
        int awayGoals = 0;
        int redCardsHome = 0;
        int redCardsAway = 0;
        IMatchAlternativeEvents event = IMatchAlternativeEvents.DEFAULT;
        ITeam possessionTeam = null;
        int passingSequenceCount = 0;

        addMatchEvent(imatch, 0, MATCH_INTRODUCTION_DESCRIPTION, null);
        
        for (int minute = 1; minute <= 90; minute++) {
            
            switch (event) {
                case DEFAULT:
                    
                    int isEventHappening = random.nextInt(100) + 1;
                    
                    if(isEventHappening > EVENT_CHANCE) {
                        continue;
                    }   
                    
                    int whichEventType = random.nextInt(100) + 1;
                    
                    if (whichEventType < FOUL_CHANCE) {
                        
                        boolean favorHomeTeam = chooseTeam(redCardsHome, redCardsAway);
                        boolean isRedCard = chooseCard();
                        
                        if(isRedCard) {
                            
                            if(favorHomeTeam) {
                                
                                redCardsHome++;
                                IPlayer player = chooseRandomPlayer(homeTeam);
                                String description =  minute + RED_CARD_DESCRIPTION + player.getName();
                                addMatchEvent(imatch, minute, description, homeTeam.getClub());
                            } else {
                                
                                redCardsAway++;
                                IPlayer player = chooseRandomPlayer(awayTeam);
                                String description =  minute + RED_CARD_DESCRIPTION + player.getName();
                                addMatchEvent(imatch, minute, description, awayTeam.getClub());
                            }
                        } else {
                            
                            if(favorHomeTeam) {

                                IPlayer player = chooseRandomPlayer(homeTeam);
                                String foulDescription = minute + FOUL_DESCRIPTION + player.getName();
                                addMatchEvent(imatch, minute, foulDescription, homeTeam.getClub());
                            } else {
                                
                                IPlayer player = chooseRandomPlayer(awayTeam);
                                String foulDescription = minute + FOUL_DESCRIPTION + player.getName();
                                addMatchEvent(imatch, minute, foulDescription, homeTeam.getClub());
                            }
                        }
                    } else if(whichEventType < FOUL_CHANCE + SHOT_CHANCE) {
                        
                        boolean favorHomeTeam = chooseTeam(redCardsHome, redCardsAway);
                        
                        if (favorHomeTeam) {
                            
                            possessionTeam = homeTeam;
                        } else {
                            possessionTeam = awayTeam;
                        }
                        
                        IPlayer playerShooting = null;

                        do {
                            playerShooting = chooseRandomPlayer(possessionTeam);
                        } while (playerShooting.getPosition().getDescription().equals("Goalkeeper"));            
                    
                        if(successfulShoot(playerShooting)) {
                            
                            IGoalEventClss goalEvent = new IGoalEventClss(playerShooting, minute, possessionTeam.getClub());
                            imatch.addEvent(goalEvent);

                            if(possessionTeam == homeTeam) {

                                homeGoals++;
                            } else {
                                awayGoals++;
                            }

                            possessionTeam = switchPossessionTeam(possessionTeam, homeTeam, awayTeam);
                            event = IMatchAlternativeEvents.PASS;
                            passingSequenceCount = 0;

                        } else {
                            String description = minute + FAILED_SHOT_DESCRIPTION + playerShooting.getName();
                            addMatchEvent(imatch, minute, description, possessionTeam.getClub());
                            
                            possessionTeam = switchPossessionTeam(possessionTeam, homeTeam, awayTeam);
                            event = IMatchAlternativeEvents.GOALKICK;
                        }  
                        
                    } else if(whichEventType < FOUL_CHANCE + SHOT_CHANCE + PASS_CHANCE) {
                        
                        boolean favorHomeTeam = chooseTeam(redCardsHome, redCardsAway);                      
                        
                        if(favorHomeTeam) {
                            
                            possessionTeam = homeTeam;
                        } else {
                            possessionTeam = awayTeam;
                        }
                        
                        while(passingSequenceCount < 3) {
                            
                            IPlayer playerPassing = chooseRandomPlayer(possessionTeam);
                            
                            if(successfulPass(playerPassing)) {
                                
                                passingSequenceCount++;
                                String description = minute + PASS_DESCRIPTION + playerPassing.getName();
                                addMatchEvent(imatch, minute, description, possessionTeam.getClub());
                            } else {
                                passingSequenceCount = 0;
                                event = IMatchAlternativeEvents.DEFAULT;
                                
                                String description = minute +  FAILED_PASS_DESCRIPTION + playerPassing.getName();
                                addMatchEvent(imatch, minute, description, possessionTeam.getClub());
                                break;
                            }
                        }
                        if(passingSequenceCount == 3) {
                            event = IMatchAlternativeEvents.SHOOT;
                        }
                        
                    } else {
                        
                        boolean favorHomeTeam = chooseTeam(redCardsHome, redCardsAway);                
                        
                        if(successfulGoalkick()) {
                            
                            if(favorHomeTeam) {
                                
                                possessionTeam = homeTeam;
                                String description = minute + SUCCESS_GOALKICK_DESCRIPTION + homeTeam.getClub().getName();
                                addMatchEvent(imatch, minute, description, homeTeam.getClub());
                            } else {
                                possessionTeam = awayTeam;
                                String description = minute + SUCCESS_GOALKICK_DESCRIPTION + awayTeam.getClub().getName();
                                addMatchEvent(imatch, minute, description, awayTeam.getClub());
                            }
                            event = IMatchAlternativeEvents.PASS;
                            passingSequenceCount = 1;
                          
                        } else {
                            event = IMatchAlternativeEvents.DEFAULT;
                        }
                    }   
                    break;
                    
                case PASS:
                    
                    IPlayer playerPassing = chooseRandomPlayer(possessionTeam);
                    
                    if(successfulPass(playerPassing)) {
                        
                        passingSequenceCount++;
                        
                        if(passingSequenceCount >= 3) {
                            
                            event = IMatchAlternativeEvents.SHOOT;
                        }
                        String description = minute + PASS_DESCRIPTION + playerPassing.getName();
                        addMatchEvent(imatch, minute, description, possessionTeam.getClub());
                        
                    } else {
                        passingSequenceCount = 0;
                        event = IMatchAlternativeEvents.DEFAULT;
                        
                        String description = minute + FAILED_PASS_DESCRIPTION + playerPassing.getName();
                        addMatchEvent(imatch, minute, description, possessionTeam.getClub());
                        passingSequenceCount = 0;
                    }  
                    break;
                    
                case SHOOT:
                    
                    IPlayer playerShooting = null;

                    do {
                        playerShooting = chooseRandomPlayer(possessionTeam);
                    } while (playerShooting.getPosition().getDescription().equals("Goalkeeper"));               
                    
                    if(successfulShoot(playerShooting)) {
                        
                        if(possessionTeam == homeTeam) {
                            
                            homeGoals++;
                        } else {
                            awayGoals++;
                        }

                        IGoalEventClss goalEvent = new IGoalEventClss(playerShooting, minute, possessionTeam.getClub());
                        imatch.addEvent(goalEvent);
                        
                        possessionTeam = switchPossessionTeam(possessionTeam, homeTeam, awayTeam);
                        event = IMatchAlternativeEvents.PASS;
                        passingSequenceCount = 0;
                        
                    } else {
                        String description = minute + FAILED_SHOT_DESCRIPTION + playerShooting.getName();
                        addMatchEvent(imatch, minute, description, possessionTeam.getClub());
                        
                        possessionTeam = switchPossessionTeam(possessionTeam, homeTeam, awayTeam);
                        event = IMatchAlternativeEvents.GOALKICK;
                    }  
                    break;
                    
                case GOALKICK: 

                    if(successfulGoalkick()) {
                        
                        String description = minute + SUCCESS_GOALKICK_DESCRIPTION + possessionTeam.getClub().getName();
                        addMatchEvent(imatch, minute, description, possessionTeam.getClub());
                        
                        event = IMatchAlternativeEvents.PASS;
                        passingSequenceCount = 1;
                    } else {
                        
                        String description = minute + FAILED_GOALKICK_DESCRIPTION + possessionTeam.getClub().getName();
                        addMatchEvent(imatch, minute, description, possessionTeam.getClub());
                        
                        event = IMatchAlternativeEvents.DEFAULT;
                    }
                    break;
                    
                default:
                    break;
            }    
        } 
        imatch.setPlayed();
    } 
    
    /**
     * Randomly decides which team gains advantage, with influence on the number of red cards (players on the field).
     * @param redCardsHome Number of red cards for the home team.
     * @param redCardsAway Number of red cards for the away team.
     * @return true if the home team is selected, false if the away team is selected.
     */
    private boolean chooseTeam(int redCardsHome, int redCardsAway) {
        
        int playersHome = 11 - redCardsHome;
        int playersAway = 11 - redCardsAway;

        int total = playersHome + playersAway;
        int randomTeamNumber = random.nextInt(total) + 1;

        if (randomTeamNumber <= playersHome) {
            return true; 
        } else {
            return false; 
        }
    }
    
    /**
     * Switches ball possession from the current team to the opponent.
     * @param possessionTeam The team currently in possession.
     * @param homeTeam The home team.
     * @param awayTeam The away team.
     * @return The team that now has possession.
     */
    private ITeam switchPossessionTeam(ITeam possessionTeam, ITeam homeTeam, ITeam awayTeam) {
        
        if(possessionTeam == homeTeam) {
            
            possessionTeam = awayTeam;
        } else {
            possessionTeam = homeTeam;
        }

        return possessionTeam;
    }
    
    /**
     * Selects a random player from the given team.
     * @param team The team to select a player.
     * @return A selected player.
     */
    private IPlayer chooseRandomPlayer(ITeam team) {
        
        IPlayer[] players = team.getPlayers();
        int randomPlayerNumber = random.nextInt(players.length);
        
        return players[randomPlayerNumber];
    }
            
    /**
     * Determines if a red card is apply during a foul event according to the red card chance (5%).
     * @return true if it is a red card, false otherwise.
     */
    private boolean chooseCard() {
        
        int isRedCard = random.nextInt(100) + 1;
            
        if (isRedCard < RED_CARD_CHANCE) {
            return true;
        } else {
            return false;
        } 
    }

    /**
     * Determines if a pass attempt is successful.
     * @param playerPassing The player attempting the pass.
     * @return true if the pass is successful, false otherwise.
     */
    private boolean successfulPass(IPlayer playerPassing) {
        
        int successChance;

        if (playerPassing.getPosition().getDescription().equalsIgnoreCase("Goalkeeper")) {
            successChance = 70;
        } else {
            successChance = playerPassing.getPassing();
        }

        int wasSuccessful = random.nextInt(100) + 1;

        if (wasSuccessful <= successChance) {
            return true;
        } else {
            return false;
        }
    } 
    
    /**
     * Determines if a shot attempt by a player results in a goal.
     * @param playerShooting The player attempting the shot.
     * @return true if the shot results in a goal, false otherwise.
     */
    private boolean successfulShoot(IPlayer playerShooting) {
        
        int successChance;

        successChance = playerShooting.getShooting() - GOALKEEPER_SAVE_CHANCE;

        int wasSuccessful = random.nextInt(100) + 1;

        if (wasSuccessful <= successChance) {
            return true;
        } else {
            return false;
        }
    }
    
    /**
     * Determines the success of a goal kick.
     * @return true if the goal kick is successful, false otherwise.
     */
    private boolean successfulGoalkick() {

        int wasSuccessful = random.nextInt(100) + 1;

        if (wasSuccessful <= SUCCESSFUL_GOALKICK_CHANCE) {
            return true;
        } else {
            return false;
        }
    }
    
    /**
     * Adds a match event to the events array.
     * @param match The match that is being played.
     * @param minute The minute at which the event occurred.
     * @param description The description of the event.
     * @param club The club associated with the event (can be null if it is not associated to any club).
     */
    private void addMatchEvent(IMatch match, int minute, String description, IClub club) {
        
        IEvent event = new IEventClss(minute, description, club);
        match.addEvent(event);
    }
}

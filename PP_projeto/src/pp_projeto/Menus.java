package pp_projeto;

import com.ppstudios.footballmanager.api.contracts.event.IGoalEvent;
import com.ppstudios.footballmanager.api.contracts.league.ILeague;
import com.ppstudios.footballmanager.api.contracts.league.ISeason;
import com.ppstudios.footballmanager.api.contracts.match.IMatch;
import com.ppstudios.footballmanager.api.contracts.player.IPlayer;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import pp_8230289_8230125.data.IExporterClss;
import pp_8230289_8230125.event.IEventManagerClss;
import pp_8230289_8230125.league.ISeasonClss;
import pp_8230289_8230125.simulation.IMatchSimulatorStrategyClss;
import pp_8230289_8230125.htmlgenerators.IClubHtmlGeneratorClss;
import pp_8230289_8230125.htmlgenerators.IMatchHtmlGeneratorClss;
import pp_8230289_8230125.htmlgenerators.ISeasonHtmlGeneratorClss;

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
 * Class responsible for managing the main and secondary menus of the application and the respective functions.
 */
public class Menus {

    private static final String BIG_LINE_SEPARATION = "\n-------------------------------------------------------------------------\n";
    private static final String SMALL_LINE_SEPARATION = "\n--------------------------------\n";
    
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Displays the main menu.
     */
    public static boolean MainMenu(ILeague league) {

        int choice;

        do {
            System.out.println("---------- MAIN MENU ----------");
            System.out.println("1. Test/Show League Example");
            System.out.println("2. Exit");
            System.out.print("Select an option: ");

            choice = readInt();

            switch(choice) {
                case 1:
                    MenuSecundary(league);
                    break;
                case 2:    
                    if(league.getSeasons()[0].isSeasonComplete() == false){
                       System.out.println("Exiting the program...");
                       return false;
                    }
                    return true;
                default:
                    System.out.println("Invalid option. Please try again.");
            }

        } while(choice != 2);
        return false;
    }

    /**
     * Displays the main league demonstration menu.
     * Allows access to lists or simulations.
     */
    public static void MenuSecundary(ILeague league) {

        int choice;

        do {
            System.out.println("\n---------- LEAGUE DEMONSTRATION MENU ----------");
            System.out.println("1. Lists");
            System.out.println("2. Simulations");
            System.out.println("3. Back to Main Menu");
            System.out.print("Select an option: ");

            choice = readInt();

            switch(choice) {
                case 1:
                    MenuSecundaryOption1(league);
                    break;
                case 2:
                    MenuSecundaryOption2(league);
                    break;
                case 3: 
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }

        } while(choice != 3);
    }

    /**
     * Displays the list menu with options to view the lists of players by club, the clubs in the season, or the season schedule.
     */
    public static void MenuSecundaryOption1(ILeague league) {

        int choice;

        do {
            System.out.println("\n---------- LISTS MENU ----------");
            System.out.println("1. List Players By Club");
            System.out.println("2. List Clubs");
            System.out.println("3. List Schedule");
            System.out.println("4. Back");
            System.out.print("Select an option: ");

            choice = readInt();

            switch(choice) {
                case 1:
                    listPlayersByClub(league);
                    break;
                case 2:
                    listClubs(league);
                    break;
                case 3:
                    listSchedule(league);
                    break;
                case 4:
                    
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }

        } while(choice != 4);
    }
    
    public static void MenuSecundaryOption2(ILeague league) {

        int choice;

        do {
            System.out.println("\n---------- SIMULATIONS MENU ----------");
            System.out.println("1. Simulate Match");
            System.out.println("2. Simulate Round");
            System.out.println("3. Simulate Season");
            System.out.println("4. Reset Season");
            System.out.println("5. Back");
            System.out.print("Select an option: ");

            choice = readInt();

            switch(choice) {
                case 1:
                    simulateMatch(league);
                    break;
                case 2:
                    simulateRound(league);
                    break;
                case 3:
                    simulateSeason(league);
                    break;
                case 4:
                    league.getSeasons()[0].resetSeason();
                    System.out.println("Season has been reset successfully");
                    break;
                case 5:
                    
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while(choice != 5);
    }

    /**
     * Reads a valid integer from the console. If the input is invalid, it asks again.
     * @return the integer value read
     */
    private static int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.next();
        }
        return scanner.nextInt();
    }
    
    /**
     * Lists all players by their clubs for the current season.
     * @param league the league 
     */
    private static void listPlayersByClub(ILeague league) {
        
        ISeason season = league.getSeasons()[0];
        
        System.out.print(BIG_LINE_SEPARATION + "Season " + season.getYear() + BIG_LINE_SEPARATION); 
        
        for(IClub club : season.getCurrentClubs()) {
            
            if(club != null) {
                
                System.out.print(SMALL_LINE_SEPARATION + "Club: " + club.getName() + SMALL_LINE_SEPARATION);
            
                for(IPlayer player : club.getPlayers()) {

                    if(player != null) {

                        System.out.println(" - " + player.getName());
                    }    
                }
            }
        } 
    }
    
    /**
     * Lists all clubs of the current season.
     * @param league the league
     */
    private static void listClubs(ILeague league) {
        
        ISeason season = league.getSeasons()[0];

        System.out.print(BIG_LINE_SEPARATION + "Season " + season.getYear() + SMALL_LINE_SEPARATION);    

        for(IClub club : season.getCurrentClubs()) {
            if (club != null) {
            
                System.out.println(" - " + club.getName());
            }
        }
    }
    
    /**
     * Lists the complete schedule of the current season.
     * @param league the league
     */
    private static void listSchedule(ILeague league) {
        
        ISeason season = league.getSeasons()[0];
        int maxRounds = season.getMaxRounds();

        System.out.print(BIG_LINE_SEPARATION + "Season " + season.getYear() + BIG_LINE_SEPARATION);    
        

        for (int round = 0; round < maxRounds; round++) {

            IMatch[] roundMatches = season.getMatches(round);
            System.out.println(SMALL_LINE_SEPARATION + "Round " + (round + 1) + SMALL_LINE_SEPARATION);

            for (IMatch match : roundMatches) {
                if (match != null && match.getHomeClub() != null && match.getAwayClub() != null) {
                    System.out.println(match.getHomeClub().getName() + " vs " + match.getAwayClub().getName());
                } else {
                    System.out.println("Null match was found in round " + (round + 1));
                }
            }
        }
    }
    
    /**
     * Simulates the next unplayed match of the current season.
     * @param league the league
     */
    private static void simulateMatch(ILeague league) {
        
        ISeason season = league.getSeasons()[0];

        if(season.isSeasonComplete()) {
            System.out.println("All matches have already been played. To continue, you must select the option reset season.");
            return;
        }
        
        IMatch[] matches = season.getMatches();

        for(int i = 0; i < matches.length; i++) {
            
            IMatch match = matches[i];
            
            if(!match.isPlayed()) {
               
                IMatchSimulatorStrategyClss simulador = new IMatchSimulatorStrategyClss();
                simulador.simulate(match);
                
                try {
                    IMatchHtmlGeneratorClss.generate(match, match.getHomeClub().getName() + " vs " + match.getAwayClub().getName() + ".html");
                } catch (IOException ex) {
                    System.err.println("Error generating match HTML: " + match.getHomeClub().getName() + " vs " + match.getAwayClub().getName()); 
                    ex.printStackTrace();
                }
                
                System.out.println(BIG_LINE_SEPARATION);
                
                for(int j = 0; j < match.getEventCount(); j++) {
                    System.out.println(match.getEvents()[j].getDescription());
                }

                String result = season.displayMatchResult(match);
                System.out.println("Match " + (i + 1) + ": " + result);
                
                ((ISeasonClss) season).advanceRoundIfComplete();
                return;
            }
        }
    }
    
    /**
     * Simulates the current round of the season.
     * @param league the league
     */
    private static void simulateRound(ILeague league) {
        
        ISeason season = league.getSeasons()[0];
        season.setMatchSimulator(new IMatchSimulatorStrategyClss());

        if(season.isSeasonComplete()) {
            System.out.println("All rounds have already been simulated. To continue, reset the season.");
            return;
        } else {
            season.simulateRound();
        }

        IMatch[] roundMatches = season.getMatches(season.getCurrentRound() - 1);
    
        System.out.println("\nRound " + season.getCurrentRound() + ":");

        for(int i = 0; i < roundMatches.length; i++) {
            
            IMatch match = roundMatches[i];
            
            if(match == null) {
                System.out.println("Match " + (i + 1) + " is null");
                continue; 
            }

            String result = season.displayMatchResult(match);
            System.out.println("Match " + (i + 1) + ": " + result);
        }
        ((ISeasonClss) season).printStandings();
    }
    
    /**
     * Simulates the season.
     * @param league the league
     */
    private static void simulateSeason(ILeague league) {
        
        ISeason season = league.getSeasons()[0];
        season.setMatchSimulator(new IMatchSimulatorStrategyClss());
        
        if(season.isSeasonComplete()) {
            System.out.println("The season have already been played. To continue, you must select the option reset season.");
            return;
        } else {
            season.simulateSeason();
        }
        
        for(int round = 0; round < season.getMaxRounds(); round++) {

            System.out.println("\nRound " + (round + 1) + ":");

            IMatch[] matches = season.getMatches(round);

            for(int i = 0; i < matches.length; i++) {
                
                IMatch match = matches[i];

                if(match == null) {
                    System.out.println("Match " + (i + 1) + " is null");
                    continue; 
                }
                
                String result = season.displayMatchResult(match);
                System.out.println("Match " + (i + 1) + ": " + result);
            }
        }
        ((ISeasonClss) season).printStandings();
        
        ISeasonHtmlGeneratorClss.generate((ISeasonClss)season, season.getName() + ".html");

        for(IClub club : season.getCurrentClubs()) {
            
            if(club != null) {
                
                try {
                    IClubHtmlGeneratorClss.generate(club, club.getName() + ".html");
                } catch (IOException ex) {
                    System.err.println("Error generating club HTML: " + club.getName()); 
                    ex.printStackTrace();
                }
            }
        }
    }
}
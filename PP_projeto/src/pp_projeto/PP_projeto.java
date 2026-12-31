package pp_projeto;

import com.ppstudios.footballmanager.api.contracts.data.IExporter;
import com.ppstudios.footballmanager.api.contracts.player.PreferredFoot;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import com.ppstudios.footballmanager.api.contracts.player.IPlayer;
import com.ppstudios.footballmanager.api.contracts.player.IPlayerPosition;
import com.ppstudios.footballmanager.api.contracts.team.IFormation;
import com.ppstudios.footballmanager.api.contracts.team.ITeam;
import com.ppstudios.footballmanager.api.contracts.match.IMatch;
import com.ppstudios.footballmanager.api.contracts.event.IEvent;
import com.ppstudios.footballmanager.api.contracts.event.IGoalEvent;
import com.ppstudios.footballmanager.api.contracts.league.ILeague;
import com.ppstudios.footballmanager.api.contracts.league.ISchedule;

import java.io.IOException;
import java.time.LocalDate;
import pp_8230289_8230125.data.IExporterClss;
import pp_8230289_8230125.data.IImporterClss;
import pp_8230289_8230125.event.IEventClss;
import pp_8230289_8230125.event.IEventManagerClss;
import pp_8230289_8230125.event.IGoalEventClss;
import pp_8230289_8230125.league.ILeagueClss;
import pp_8230289_8230125.league.IScheduleClss;
import pp_8230289_8230125.league.ISeasonClss;

import pp_8230289_8230125.player.IPlayerClss;
import pp_8230289_8230125.player.IPlayerPositionClss;
import pp_8230289_8230125.team.IClubClss;
import pp_8230289_8230125.team.IFormationClss;
import pp_8230289_8230125.team.ITeamClss;
import pp_8230289_8230125.match.IMatchClss;
import pp_8230289_8230125.simulation.IMatchSimulatorStrategyClss;
import pp_projeto.Menus;

public class PP_projeto {

     /**
     * Main program and the usage of various classes and methods of a football league management.
     *  This method initializes the application and presents the main menu to the user for interacting with clubs, matches and standings in one season.
     * After the menu, the program checks if the season is completed, and if true, export the season information to a JSON file.,
     * @param args Command-line arguments (.,
     */
    public static void main(String[] args) throws IOException {
        
        
        int count  = 1;

        IPlayerPosition goalkeeper = new IPlayerPositionClss("Goalkeeper");
        IPlayerPosition defender = new IPlayerPositionClss("Defender");
        IPlayerPosition midfielder = new IPlayerPositionClss("Midfielder");
        IPlayerPosition forward = new IPlayerPositionClss("Forward");
        
        
        IPlayer[] benficaPlayers = {
            new IPlayerClss("João Neves", LocalDate.of(2004, 9, 27), "Português", "1", 87, 78, 85, 84, 79, 1.74f, 65.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Otamendi", LocalDate.of(1988, 2, 12), "Argentino", "2", 30, 70, 75, 80, 72, 1.83f, 78.0f, defender, PreferredFoot.Right),
            new IPlayerClss("Di María", LocalDate.of(1988, 2, 14), "Argentino", "3", 11, 85, 88, 75, 84, 1.80f, 70.0f, forward, PreferredFoot.Left),
            new IPlayerClss("António Silva", LocalDate.of(2003, 10, 31), "Português", "4", 4, 72, 70, 79, 76, 1.87f, 78.0f, defender, PreferredFoot.Right),
            new IPlayerClss("Trubin", LocalDate.of(2001, 8, 1), "Ucraniano", "5", 1, 50, 60, 85, 68, 1.99f, 86.0f, goalkeeper, PreferredFoot.Right),
            new IPlayerClss("Aursnes", LocalDate.of(1996, 12, 10), "Norueguês", "6", 8, 75, 76, 78, 74, 1.79f, 71.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Bah", LocalDate.of(1997, 10, 1), "Dinamarquês", "7", 6, 73, 70, 74, 70, 1.78f, 70.0f, defender, PreferredFoot.Right),
            new IPlayerClss("Rafa Silva", LocalDate.of(1993, 5, 17), "Português", "8", 27, 80, 83, 76, 81, 1.70f, 66.0f, forward, PreferredFoot.Right),
            new IPlayerClss("Kokçu", LocalDate.of(2000, 12, 29), "Turco", "9", 10, 74, 79, 80, 75, 1.76f, 72.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Morato", LocalDate.of(2001, 6, 30), "Brasileiro", "10", 5, 69, 72, 77, 73, 1.90f, 82.0f, defender, PreferredFoot.Left),
            new IPlayerClss("Musa", LocalDate.of(1998, 3, 6), "Croata", "11", 33, 76, 74, 79, 78, 1.85f, 79.0f, forward, PreferredFoot.Right)
        };

        IPlayer[] sportingPlayers = {
            new IPlayerClss("Pedro Gonçalves", LocalDate.of(1998, 6, 28), "Português", "12", 8, 82, 86, 80, 79, 1.73f, 68.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Gonçalo Inácio", LocalDate.of(2001, 8, 25), "Português", "13", 25, 68, 70, 78, 74, 1.86f, 77.0f, defender, PreferredFoot.Left),
            new IPlayerClss("Gyökeres", LocalDate.of(1998, 6, 4), "Sueco", "14", 9, 86, 75, 82, 85, 1.87f, 88.0f, forward, PreferredFoot.Right),
            new IPlayerClss("Franco Israel", LocalDate.of(2000, 4, 22), "Uruguaio", "15", 12, 52, 58, 83, 70, 1.90f, 80.0f, goalkeeper, PreferredFoot.Right),
            new IPlayerClss("Morten Hjulmand", LocalDate.of(1999, 6, 25), "Dinamarquês", "16", 42, 70, 80, 81, 78, 1.85f, 75.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Nuno Santos", LocalDate.of(1995, 3, 13), "Português", "17", 11, 74, 76, 78, 77, 1.77f, 72.0f, midfielder, PreferredFoot.Left),
            new IPlayerClss("Sebastián Coates", LocalDate.of(1990, 10, 7), "Uruguaio", "18", 4, 67, 70, 76, 73, 1.96f, 90.0f, defender, PreferredFoot.Right),
            new IPlayerClss("Matheus Reis", LocalDate.of(1995, 2, 18), "Brasileiro", "19", 2, 65, 68, 74, 71, 1.83f, 77.0f, defender, PreferredFoot.Left),
            new IPlayerClss("Trincão", LocalDate.of(1999, 12, 29), "Português", "20", 17, 78, 80, 75, 76, 1.84f, 73.0f, forward, PreferredFoot.Left),
            new IPlayerClss("Morita", LocalDate.of(1995, 5, 10), "Japonês", "21", 5, 71, 74, 78, 74, 1.75f, 70.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Paulinho", LocalDate.of(1992, 11, 9), "Português", "22", 20, 79, 78, 76, 75, 1.88f, 81.0f, forward, PreferredFoot.Right)
        };

        IPlayer[] portoPlayers = {
            new IPlayerClss("Pepe", LocalDate.of(1983, 2, 26), "Português", "23", 3, 66, 70, 84, 76, 1.88f, 81.0f, defender, PreferredFoot.Right),
            new IPlayerClss("Iván Marcano", LocalDate.of(1987, 6, 23), "Espanhol", "24", 5, 64, 68, 79, 72, 1.85f, 80.0f, defender, PreferredFoot.Left),
            new IPlayerClss("Otávio", LocalDate.of(1995, 2, 9), "Português", "25", 25, 78, 82, 77, 80, 1.72f, 65.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Galeno", LocalDate.of(1997, 10, 21), "Brasileiro", "26", 13, 80, 85, 74, 79, 1.79f, 70.0f, forward, PreferredFoot.Right),
            new IPlayerClss("Taremi", LocalDate.of(1992, 7, 18), "Iraniano", "27", 9, 81, 78, 75, 82, 1.87f, 80.0f, forward, PreferredFoot.Right),
            new IPlayerClss("Evanilson", LocalDate.of(1999, 10, 6), "Brasileiro", "28", 30, 79, 76, 74, 80, 1.83f, 76.0f, forward, PreferredFoot.Right),
            new IPlayerClss("Alan Varela", LocalDate.of(2001, 7, 4), "Argentino", "29", 22, 74, 76, 78, 75, 1.77f, 73.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Zaidu", LocalDate.of(1997, 6, 5), "Nigeriano", "30", 12, 72, 70, 76, 70, 1.82f, 75.0f, defender, PreferredFoot.Left),
            new IPlayerClss("João Mário", LocalDate.of(2000, 1, 3), "Português", "31", 23, 70, 72, 74, 72, 1.78f, 72.0f, defender, PreferredFoot.Right),
            new IPlayerClss("Diogo Costa", LocalDate.of(1999, 9, 19), "Português", "32", 99, 52, 60, 88, 72, 1.86f, 82.0f, goalkeeper, PreferredFoot.Right),
            new IPlayerClss("Nico González", LocalDate.of(2002, 1, 3), "Espanhol", "33", 16, 75, 78, 77, 74, 1.86f, 77.0f, midfielder, PreferredFoot.Right)
        };
        
        IPlayer[] bragaPlayers = {
            new IPlayerClss("Matheus", LocalDate.of(1992, 3, 29), "Brasileiro", "34", 1, 52, 58, 85, 71, 1.85f, 81.0f, goalkeeper, PreferredFoot.Right),
            new IPlayerClss("Sequeira", LocalDate.of(1990, 8, 4), "Português", "35", 5, 67, 70, 75, 72, 1.81f, 76.0f, defender, PreferredFoot.Left),
            new IPlayerClss("Ricardo Horta", LocalDate.of(1994, 9, 15), "Português", "36", 21, 80, 82, 77, 78, 1.73f, 69.0f, forward, PreferredFoot.Right),
            new IPlayerClss("Bruma", LocalDate.of(1994, 10, 24), "Português", "37", 7, 79, 80, 75, 76, 1.73f, 67.0f, forward, PreferredFoot.Right),
            new IPlayerClss("Niakaté", LocalDate.of(1999, 1, 8), "Francês", "38", 4, 72, 70, 78, 74, 1.84f, 75.0f, defender, PreferredFoot.Left),
            new IPlayerClss("Djaló", LocalDate.of(1996, 4, 10), "Português", "39", 6, 68, 70, 76, 70, 1.80f, 74.0f, defender, PreferredFoot.Right),
            new IPlayerClss("Al Musrati", LocalDate.of(1996, 4, 6), "Líbio", "40", 8, 76, 79, 80, 76, 1.86f, 77.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Castro", LocalDate.of(1992, 8, 3), "Português", "41", 88, 70, 75, 78, 74, 1.76f, 72.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Pizzi", LocalDate.of(1989, 10, 6), "Português", "42", 22, 78, 80, 77, 76, 1.76f, 70.0f, midfielder, PreferredFoot.Right),
            new IPlayerClss("Abel Ruiz", LocalDate.of(2000, 1, 28), "Espanhol", "43", 9, 76, 74, 76, 78, 1.82f, 75.0f, forward, PreferredFoot.Right),
            new IPlayerClss("Victor Gómez", LocalDate.of(2000, 4, 1), "Espanhol", "44", 2, 70, 72, 74, 71, 1.75f, 69.0f, defender, PreferredFoot.Right)
        };
    
        IClub benfica = new IClubClss("SLB", "Portugal", 1904, "", "Sport Lisboa e Benfica", "Estádio da Luz");
        IClub sporting = new IClubClss("SCP", "Portugal", 1906, "", "Sporting Clube de Portugal", "Estádio José Alvalade"); 
        IClub porto = new IClubClss("FCP", "Portugal", 1893, "", "Futebol Clube do Porto", "Estádio do Dragão");
        IClub braga = new IClubClss("SCB", "Portugal", 1921, "", "Sporting Clube de Braga", "Estádio Municipal de Braga");

        for (IPlayer p : benficaPlayers) {
            try {
                benfica.addPlayer(p);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.err.println("Error adding player to Benfica: " + p.getName() + " - " + e.getMessage());
            }
        }

        for (IPlayer p : sportingPlayers) {
            try {
                sporting.addPlayer(p);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.err.println("Error adding player to Sporting: " + p.getName() + " - " + e.getMessage());
            }
        }
        
        for (IPlayer p : portoPlayers) {
            try {
                porto.addPlayer(p);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.err.println("Error adding player to Porto: " + p.getName() + " - " + e.getMessage());
            }
        }

        for (IPlayer p : bragaPlayers) {
            try {
                braga.addPlayer(p);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.err.println("Error adding player to Braga: " + p.getName() + " - " + e.getMessage());
            }
        }
        
        
        
        ITeam team1 = new ITeamClss(benfica);
        IEvent event1 = new IEventClss(11, "Ouve uma falta no jogo por partida da home team", benfica);
        IGoalEvent goalEvent = new IGoalEventClss(benficaPlayers[1], 45, benfica);
        ISeasonClss temporada2024 = new ISeasonClss("liga portuguesa", 2024, 34);
        ILeague league = new ILeagueClss("Liga Portuguesa");
        
        temporada2024.addClub(benfica);
        temporada2024.addClub(sporting);
        temporada2024.addClub(porto);
        temporada2024.addClub(braga);
        temporada2024.generateSchedule();
        
        ISchedule schedule = temporada2024.getSchedule();
                
        temporada2024.getMaxRounds();
        
        
        System.out.println(league.createSeason(temporada2024));
        league.getSeasons();
        IMatchSimulatorStrategyClss mss = new IMatchSimulatorStrategyClss();
        temporada2024.setMatchSimulator(mss);
        temporada2024.simulateSeason();

        
        
        IEventClss[] events = new IEventClss[count];
        IGoalEventClss[] goalEvents = new IGoalEventClss[count];
        ILeagueClss[] leagues = new ILeagueClss[count];
        IScheduleClss[] schedules = new IScheduleClss[count];
        ISeasonClss[] seasons = new ISeasonClss[count];
        IMatchClss[] matches = (IMatchClss[]) temporada2024.getMatches();
        IPlayerClss[] players = new IPlayerClss[100];
        IClubClss[] clubs = new IClubClss[count];
        ITeamClss[] teams = new ITeamClss[count];
        
        events[0] = (IEventClss) event1;
        goalEvents[0] = (IGoalEventClss) goalEvent;
        leagues[0] = (ILeagueClss) league;
        schedules[0] = (IScheduleClss) schedule;
        seasons[0] = (ISeasonClss) temporada2024;
        players[0] = (IPlayerClss) benficaPlayers[0];
        players[1] = (IPlayerClss) benficaPlayers[1];
        players[2] = (IPlayerClss) benficaPlayers[2];
        players[3] = (IPlayerClss) benficaPlayers[3];
        players[4] = (IPlayerClss) benficaPlayers[4];
        players[5] = (IPlayerClss) benficaPlayers[5];
        players[6] = (IPlayerClss) benficaPlayers[6];
        players[7] = (IPlayerClss) benficaPlayers[7];
        players[8] = (IPlayerClss) benficaPlayers[8];
        players[9] = (IPlayerClss) benficaPlayers[9];
        players[10] = (IPlayerClss) benficaPlayers[10];
        clubs[0] = (IClubClss) benfica;
        teams[0] = (ITeamClss) team1;
        
        temporada2024.exportToJson();
        
        IEventManagerClss eventss = new IEventManagerClss();
            
        for(int p = 0; p < 2; p++) {
            for(int k = 0; k < temporada2024.getMatches()[p].getEventCount(); k++) {
                
                eventss.addEvent(temporada2024.getMatches()[p].getEvents()[k]);
            }
            int eventCount = eventss.getCountlByTypeEvent(IGoalEvent.class);
            System.out.println("Existem este numero de eventos para esse tipo:" + eventCount);
        }
        Menus menus = new Menus();
        boolean isSeasonFinished = menus.MainMenu(league);
        
        if(isSeasonFinished){
            IExporterClss exporter = new IExporterClss(events, goalEvents, leagues, schedules, seasons, matches, players, clubs, teams);
            exporter.exportToJson();
        }
        
    }
}

package pp_8230289_8230125.data;

import com.ppstudios.footballmanager.api.contracts.data.IExporter;
import java.io.File;
import java.io.IOException;

import pp_8230289_8230125.event.IEventClss;
import pp_8230289_8230125.event.IGoalEventClss;

import pp_8230289_8230125.league.ILeagueClss;
import pp_8230289_8230125.league.IScheduleClss;
import pp_8230289_8230125.league.ISeasonClss;

import pp_8230289_8230125.match.IMatchClss;

import pp_8230289_8230125.player.IPlayerClss;

import pp_8230289_8230125.team.IClubClss;
import pp_8230289_8230125.team.ITeamClss;

/*
* Nome: Pedro Miguel Gonçalves Soares
* Número: 8230289
* Turma: LEI1T3
*
* Nome: Pedro Miguel Oliveira
* Número: 8230125
* Turma: LEI1T4
*/

public class IExporterClss implements IExporter {

    private IEventClss[] events;
    private IGoalEventClss[] goalEvents;

    private ILeagueClss[] leagues;
    private IScheduleClss[] schedules;
    private ISeasonClss[] seasons;

    private IMatchClss[] matches;

    private IPlayerClss[] players;

    private IClubClss[] clubs;
    private ITeamClss[] teams;
    
    /**
     * Constructs an export.
     * @param events            events to save in JSON
     * @param goalEvents     events to save in JSON
     * @param leagues          events to save in JSON
     * @param schedules       events to save in JSON
     * @param seasons          events to save in JSON
     * @param matches          events to save in JSON
     * @param players            events to save in JSON
     * @param clubs               events to save in JSON
     * @param teams              events to save in JSON
     */
    public IExporterClss(IEventClss[] events, IGoalEventClss[] goalEvents, ILeagueClss[] leagues, IScheduleClss[] schedules, ISeasonClss[] seasons, IMatchClss[] matches, IPlayerClss[] players, IClubClss[] clubs, ITeamClss[] teams){
        this.events = events;
        this.goalEvents = goalEvents;
        
        this.leagues = leagues;
        this.schedules = schedules;
        this.seasons = seasons;
        
        this.matches = matches;
        
        this.players = players;
        
        this.clubs = clubs;
        this.teams = teams;
    }
    
    /**
     * Clears all JSON files and then calls the functions to be Exported to new Json files.
     * @throws IOException If an I/O error occurs during file writing.
     */
    @Override
    public void exportToJson() throws IOException {
        
        String directoryPath = ".";
        File directory = new File(directoryPath);

        if (directory.exists() && directory.isDirectory()) {
            File[] files = directory.listFiles();

            if (files != null) {
                for (File file : files) {
                    if (file.isFile() && file.getName().toLowerCase().endsWith(".json")) {
                        boolean deleted = file.delete();
                    }
                }
            } else {
                System.out.println("Could not list files in the directory.");
            }
        } else {
            System.out.println("The specified path is not a valid directory.");
        }

        exportArray(events);
        exportArray(goalEvents);

        exportArray(leagues);
        exportArray(schedules);
        exportArray(seasons);

        exportArray(matches);

        exportArray(players);

        exportArray(clubs);
        exportArray(teams);
    }
    
    /**
     * Goes for all arrays of classes and exports their values to Json.
     * @params array class array, is not defined and can take any value
     * @throws IOException If an I/O error occurs during file writing.
     */
    private <T> void exportArray(T[] array) throws IOException {
        if (array != null) {
            for (T item : array) {
                if (item != null) {
                    ((IExporter) item).exportToJson();
                }
            }
        }
    }
}
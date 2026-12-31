package pp_8230289_8230125.data;

import com.ppstudios.footballmanager.api.contracts.event.IGoalEvent;
import com.ppstudios.footballmanager.api.contracts.league.ILeague;
import com.ppstudios.footballmanager.api.contracts.league.ISchedule;
import com.ppstudios.footballmanager.api.contracts.league.ISeason;
import com.ppstudios.footballmanager.api.contracts.match.IMatch;
import com.ppstudios.footballmanager.api.contracts.player.IPlayer;
import com.ppstudios.footballmanager.api.contracts.player.PreferredFoot;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.stream.Stream;
import org.json.JSONArray;
import org.json.JSONObject;
import pp_8230289_8230125.league.ILeagueClss;
import pp_8230289_8230125.league.ISeasonClss;
import pp_8230289_8230125.match.IMatchClss;
import pp_8230289_8230125.player.IPlayerClss;
import pp_8230289_8230125.player.IPlayerPositionClss;
import pp_8230289_8230125.team.IClubClss;
import pp_8230289_8230125.team.IFormationClss;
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

/**
 * The class provides functionality to import players, clubs, and teams from JSON files into the system.
 */
public class IImporterClss {

    private static IPlayer[] allPlayers = new IPlayer[10];
    private static int playersCount = 0;

    private static IClubClss[] allClubs = new IClubClss[10];
    private static int clubCount = 0;
    
    private static ITeamClss[] allTeams = new ITeamClss[10];
    private static int teamCount = 0;

    /**
     * Adds a player to the player list.
     * @param player the player to be added
     */
    private static IClub findClubByName(IClub[] clubs, String name) {
        for (IClub club : clubs) {
            if (club != null && club.getName().equalsIgnoreCase(name)) {
                return club;
            }
        }
        throw new IllegalArgumentException("Club not found: " + name);
    }

    /**
     * Adds a club to the internal club list.
     * @param club the club to be added
     */
    private static IMatch findMatchInSchedule(ISchedule schedule, int round, IClub home, IClub away) {
        IMatch[] matches = schedule.getMatchesForRound(round);
        for (IMatch match : matches) {
            if (match.getHomeClub().equals(home) && match.getAwayClub().equals(away)) {
                return match;
            }
        }
        throw new IllegalArgumentException("Match not found: Round " + round + " - " + home.getName() + " vs " + away.getName());
    }

    /**
     * Calls all functions to do the Import.
     * @throws IOException if an I/O error occurs
     */
    public IImporterClss() throws IOException{
        loadPlayers(".");
        loadClubs(".");
        loadTeams(".");
    }
    
    /**
     * Adds a player to the player list.
     * @param player the player to be added
     */
    private static void addPlayer(IPlayer player) {
        if (playersCount >= allPlayers.length) {
            IPlayer[] novoArray = new IPlayer[allPlayers.length * 2];
            System.arraycopy(allPlayers, 0, novoArray, 0, allPlayers.length);
            allPlayers = novoArray;
        }
        allPlayers[playersCount++] = player;
    }
    
    /**
     * Adds a team to the team list.
     * @param team the team to be added
     */
    private static void addTeam(ITeamClss team) {
        if (teamCount >= allTeams.length) {
            ITeamClss[] novoArray = new ITeamClss[allTeams.length * 2];
            System.arraycopy(allTeams, 0, novoArray, 0, allTeams.length);
            allTeams = novoArray;
        }
        allTeams[teamCount++] = team;
    }

    /**
     * Adds a club to the internal club list.
     * @param club the club to be added
     */
    private static void addClub(IClubClss club) {
        if (clubCount >= allClubs.length) {
            IClubClss[] novoArray = new IClubClss[allClubs.length * 2];
            System.arraycopy(allClubs, 0, novoArray, 0, allClubs.length);
            allClubs = novoArray;
        }
        allClubs[clubCount++] = club;
    }

    /**
     * Loads all players from JSON files in a given directory.
     * @param playersDirectory the path to the directory containing player JSON files
     * @throws IOException if an I/O error occurs
     */
    public static void loadPlayers(String playersDirectory) throws IOException {
        try (Stream<Path> paths = Files.walk(Paths.get(playersDirectory))) {
            paths
                .filter(Files::isRegularFile)
                .filter(path -> path.getFileName().toString().contains("Player") &&path.getFileName().toString().endsWith(".json"))
                .forEach(path -> {
                    try {
                        String content = Files.readString(path);
                        JSONObject p = new JSONObject(content);

                        IPlayer player = new IPlayerClss(
                            p.getString("Name"),
                            LocalDate.parse(p.getString("BirthDate")),
                            p.getString("Nationality"),
                            p.getString("Photo"),
                            p.getInt("Number"),
                            p.getInt("Shooting"),
                            p.getInt("Passing"),
                            p.getInt("Stamina"),
                            p.getInt("Speed"),
                            (float) p.getDouble("Height"),
                            (float) p.getDouble("Weight"),
                            new IPlayerPositionClss(p.getString("Position")),
                            PreferredFoot.valueOf(p.getString("Preferred Foot"))
                        );

                        addPlayer(player);
                    } catch (Exception e) {
                        System.err.println("Erro importing player: " + path + " -> " + e.getMessage());
                    }
                });
        }

        System.out.println("imported players: " + playersCount);
    }
    
    /**
     * This function does to the path and searches for all files that contain Club in the name and that end with .json
     * after that it will load the data and create the respective constructs and more  with it
     * @param clubsDirectory
     * @throws IOException 
     */
    public static void loadClubs(String clubsDirectory) throws IOException {
        try (Stream<Path> paths = Files.walk(Paths.get(clubsDirectory))) {
            paths
                .filter(Files::isRegularFile)
                .filter(path -> path.getFileName().toString().contains("Club") &&path.getFileName().toString().endsWith(".json"))
                .forEach(path -> {
                    try {
                        String content = Files.readString(path);
                        JSONObject clubJson = new JSONObject(content);

                        String name = clubJson.getString("name");
                        String country = clubJson.getString("country");
                        int foundedYear = clubJson.getInt("founded year");
                        String code = clubJson.getString("code");
                        
                        String stadiumName = clubJson.getString("stadium name");

                        IClubClss club = new IClubClss(code, country, foundedYear, "", name, stadiumName);

                        JSONArray squad = clubJson.getJSONArray("squad");
                        for (int i = 0; i < squad.length(); i++) {
                            JSONObject p = squad.getJSONObject(i);
                            String photo = p.getString("photo");
                            
                            boolean found = false;
                            for (int j = 0; j < playersCount; j++) {
                                if (allPlayers[j].getPhoto().equalsIgnoreCase(photo)) {
                                    club.addPlayer(allPlayers[j]);
                                    found = true;
                                    break;
                                }
                            }

                            if (!found) {
                                System.err.println("player no found (photo): " + photo);
                            }
                        }

                        addClub(club);

                        System.out.println("club charged: " + name);

                    } catch (Exception e) {
                        System.err.println("Error importing club: " + path + " -> " + e.getMessage());
                    }
                });
        }
    }
    
    /**
     * This function does to the path and searches for all files that contain Team in the name and that end with .json
     * after that it will load the data and create the respective constructs and more  with it
     * @param teamsDirectory
     * @throws IOException 
     */
    public static void loadTeams(String teamsDirectory) throws IOException {
        try (Stream<Path> paths = Files.walk(Paths.get(teamsDirectory))) {
            paths
                .filter(Files::isRegularFile)
                .filter(path -> path.getFileName().toString().contains("Team") &&path.getFileName().toString().endsWith(".json"))
                .forEach(path -> {
                    try {
                        String content = Files.readString(path);
                        JSONObject teamJson = new JSONObject(content);

                        String clubCode = teamJson.getString("Club code").toUpperCase();

                        IClubClss club = null;
                        for (int i = 0; i < clubCount; i++) {
                            if (allClubs[i].getCode().equalsIgnoreCase(clubCode)) {
                                club = allClubs[i];
                                break;
                            }
                        }

                        if (club == null) {
                            System.err.println("Club with code " + clubCode + " not found. Skipping team file: " + path);
                            return;
                        }

                        JSONObject formationJson = teamJson.getJSONObject("formation");
                        String formationName = teamJson.getString("formationName");
                        IFormationClss formation = new IFormationClss(formationName);

                        ITeamClss team = new ITeamClss(club);
                        team.setFormation(formation);

                        JSONArray squadArray = teamJson.getJSONArray("squad");
                        team.setCountToZero();
                        
                        addTeam(team);

                        System.out.println("Team loaded for club: " + club.getName() + ", Formation: " + formation.getDisplayName());

                    } catch (Exception e) {
                        System.err.println("Error loading team from file: " + path + " -> " + e.getMessage());
                    }
                });
        }
    }
}
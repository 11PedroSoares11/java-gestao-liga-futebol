package pp_8230289_8230125.htmlgenerators;

import pp_8230289_8230125.league.ISeasonClss;
import com.ppstudios.footballmanager.api.contracts.team.IClub;
import com.ppstudios.footballmanager.api.contracts.league.IStanding;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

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
 * Generate HTML content for a football season.
 */
public class ISeasonHtmlGeneratorClss {

    public static void generate(ISeasonClss season, String path) {
        
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            
            writer.write("<!DOCTYPE html>\n");
            writer.write("<html lang='en'>\n");
            writer.write("<head>\n");
            writer.write("<meta charset='UTF-8'>\n");
            writer.write("<title>Season - " + season.getName() + "</title>\n");
            writer.write("<style>\n");
            writer.write("body { font-family: Arial, sans-serif; background-color: #f4f4f4; margin: 20px; }\n");
            writer.write("h1, h2 { color: #333; }\n");
            writer.write("table { width: 100%; border-collapse: collapse; margin-top: 20px; }\n");
            writer.write("th, td { padding: 10px; border: 1px solid #ccc; text-align: center; }\n");
            writer.write("th { background-color: #e2e2e2; }\n");
            writer.write("ul { list-style-type: disc; margin-left: 20px; }\n");
            writer.write("</style>\n");
            writer.write("</head>\n");
            writer.write("<body>\n");

            writer.write("<h1>Season: " + season.getName() + "</h1>\n");
            writer.write("<p><strong>Year:</strong> " + season.getYear() + "</p>\n");
            writer.write("<p><strong>Number of Rounds:</strong> " + season.getMaxRounds() + "</p>\n");

            writer.write("<h2>Participating Clubs:</h2>\n");
            writer.write("<ul>\n");
            
            for(IClub club : season.getCurrentClubs()) {
                
                if(club != null) {
                    writer.write("<li>" + club.getName() + "</li>\n");
                }
            }
            writer.write("</ul>\n");

            writer.write("<h2>Standings</h2>\n");
            writer.write("<table>\n");

            writer.write("<tr>\n");
            writer.write("<th>Equipa</th>\n");
            writer.write("<th>Pontos</th>\n");
            writer.write("<th>Vitórias</th>\n");
            writer.write("<th>Empates</th>\n");
            writer.write("<th>Derrotas</th>\n");
            writer.write("<th>Golos Marcados</th>\n");
            writer.write("<th>Golos Sofridos</th>\n");
            writer.write("</tr>\n");

            IStanding[] standings = season.getLeagueStandings();
            
            for(int i = 0; i < standings.length; i++) {
                
                if(standings[i] != null && standings[i].getTeam() != null) {
                    
                    writer.write("<tr>");
                    writer.write("<td>" + standings[i].getTeam().getClub().getName() + "</td>");
                    writer.write("<td>" + standings[i].getPoints() + "</td>");
                    writer.write("<td>" + standings[i].getWins() + "</td>");
                    writer.write("<td>" + standings[i].getDraws() + "</td>");
                    writer.write("<td>" + standings[i].getLosses() + "</td>");
                    writer.write("<td>" + standings[i].getGoalScored() + "</td>");
                    writer.write("<td>" + standings[i].getGoalsConceded() + "</td>");
                    writer.write("</tr>\n");
                }
            }
            writer.write("</table>\n");
            writer.write("</body>\n");
            writer.write("</html>\n");

            System.out.println("Season HTML successfully generated at: " + path);

        } catch (IOException e) {
            System.err.println("Error generating season HTML: " + e.getMessage());
        }
    }
}
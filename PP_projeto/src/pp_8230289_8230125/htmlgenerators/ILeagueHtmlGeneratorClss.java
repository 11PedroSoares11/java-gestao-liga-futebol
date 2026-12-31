package pp_8230289_8230125.htmlgenerators;

import com.ppstudios.footballmanager.api.contracts.league.ILeague;
import com.ppstudios.footballmanager.api.contracts.league.ISeason;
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

public class ILeagueHtmlGeneratorClss {

    public static void generate(ILeague league, String path) throws IOException {
        
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {

            writer.write("<!DOCTYPE html>\n");
            writer.write("<html lang=\"en\">\n");
            writer.write("<head>\n");
            writer.write("<meta charset=\"UTF-8\">\n");
            writer.write("<title>" + league.getName() + " - League Report</title>\n");
            writer.write("<style>\n");
            writer.write("body { font-family: Arial, sans-serif; margin: 20px; }\n");
            writer.write("h1 { color: #2E86C1; }\n");
            writer.write("table { width: 60%; border-collapse: collapse; margin-bottom: 40px; }\n");
            writer.write("th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }\n");
            writer.write("th { background-color: #f2f2f2; }\n");
            writer.write("</style>\n");
            writer.write("</head>\n");
            writer.write("<body>\n");

            writer.write("<h1>League: " + league.getName() + "</h1>\n");

            ISeason[] seasons = league.getSeasons();

            for(ISeason season : seasons) {
                
                if(season == null) {
                    continue;
                }

                writer.write("<h2>Season " + season.getYear() + "</h2>\n");
                writer.write("<p>Maximum Rounds: " + season.getMaxRounds() + "</p>\n");
                writer.write("<table>\n");
                
                writer.write("<tr>\n");
                writer.write("<th>Equipa</th>\n");
                writer.write("<th>Pontos</th>\n");
                writer.write("</tr>\n");

                IStanding[] standings = season.getLeagueStandings();
                
                for(int i = 0; i < standings.length; i++) {
                    
                    if(standings[i] != null && standings[i].getTeam() != null) {
                        
                        writer.write("<tr>\n");
                        writer.write("<td>" + standings[i].getTeam().getClub().getName() + "</td>\n");
                        writer.write("<td>" + standings[i].getPoints() + "</td>\n");
                        writer.write("</tr>\n");
                    }    
                }
                writer.write("</table>\n");
            }
            writer.write("</body>\n");
            writer.write("</html>\n");
            
            System.out.println("Ficheiro HTML gerado com sucesso em: " + path);
            
        } catch (IOException e) {
            System.err.println("Error generating league HTML: " + e.getMessage());
        }
    }
}
package pp_8230289_8230125.htmlgenerators;

import com.ppstudios.footballmanager.api.contracts.match.IMatch;
import com.ppstudios.footballmanager.api.contracts.event.IEvent;
import pp_8230289_8230125.event.IEventClss;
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
 * Generate HTML content for a football match.
 */
public class IMatchHtmlGeneratorClss {

    /**
     * Generates an HTML file with information about the match.
     * @param match The match to generate the HTML.
     * @param path The path where the HTML file will be saved.
     * @throws IOException If there's an error writing the file.
     */
    public static void generate(IMatch match, String path) throws IOException {
        
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            
            writer.write("<html>\n");
            writer.write("<head><title>Match Info</title></head>\n");
            writer.write("<body>\n");
            writer.write("<p>Round: " + (match.getRound() + 1) + "</p>\n");

            if(match.isPlayed()) {
                
                int homeGoals = match.getTotalByEvent(pp_8230289_8230125.event.IGoalEventClss.class, match.getHomeClub());
                int awayGoals = match.getTotalByEvent(pp_8230289_8230125.event.IGoalEventClss.class, match.getAwayClub());
                
                writer.write("<h1>Match: Score: " + match.getHomeClub().getName() + " " + homeGoals + " - " + awayGoals + " " + match.getAwayClub().getName() + "</h1>\n");
            }
            writer.write("<h2>Events</h2>\n");
            writer.write("<ul>\n");
            
            for(IEvent event : match.getEvents()) {
                
                IEventClss e = (IEventClss) event;
                writer.write("<li>" + e.getMinute() + " min - " + e.getDescription() + "</li>\n");
                   
            }
            writer.write("</ul>\n");
            writer.write("</body>\n");
            writer.write("</html>\n");
            
            System.out.println("Season HTML successfully generated at: " + path);
            
        } catch (IOException e) {
            System.err.println("Error generating match HTML: " + e.getMessage());
        }
    }
}
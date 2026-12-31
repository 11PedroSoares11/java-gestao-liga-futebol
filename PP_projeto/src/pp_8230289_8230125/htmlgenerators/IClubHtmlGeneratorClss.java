package pp_8230289_8230125.htmlgenerators;

import com.ppstudios.footballmanager.api.contracts.team.IClub;
import com.ppstudios.footballmanager.api.contracts.player.IPlayer;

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
 * Generate HTML content for a football club.
 */
public class IClubHtmlGeneratorClss {

   /**
     * Generates an HTML file containing the club's information and writes it to the path.
     * @param club the club to export to HTML.
     * @param outputPath the path to write the HTML file to.
     * @throws IOException if an error occurs while writing the file.
     * @throws IllegalArgumentException if the club is null.
     * @throws IllegalArgumentException if the path is invalid.
     */
    public static void generate(IClub club, String outputPath) throws IOException {
        
        if(club == null) {
            throw new IllegalArgumentException("Club can not be null.");
        }
        if(outputPath == null || outputPath.trim().isEmpty()) {
            throw new IllegalArgumentException("The path is invalid.");
        }

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            
            writer.write("<!DOCTYPE html>");
            writer.write("<html lang='pt'>");
            writer.write("<head>");
            writer.write("<meta charset='UTF-8'>");
            writer.write("<title>" + club.getName() + "</title>");
            writer.write("<style>");
            writer.write("body { font-family: Arial, sans-serif; margin: 20px; }");
            writer.write(".logo { width: 150px; }");
            writer.write("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            writer.write("th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }");
            writer.write("</style>");
            writer.write("</head>");
            writer.write("<body>");

            writer.write("<h1>" + club.getName() + "</h1>");
            writer.write("<img src='" + club.getLogo() + "' alt='Logo do clube' class='logo'>");
            writer.write("<p><strong>País:</strong> " + club.getCountry() + "</p>");
            writer.write("<p><strong>Ano de Fundação:</strong> " + club.getFoundedYear() + "</p>");
            writer.write("<p><strong>Estádio:</strong> " + club.getStadiumName() + "</p>");
            writer.write("<p><strong>Código:</strong> " + club.getCode() + "</p>");

            writer.write("<h2>Jogadores</h2>");
            writer.write("<table>");
            writer.write("<tr><th>Nome</th><th>Posição</th></tr>");

            for(IPlayer player : club.getPlayers()) {
                
                if(player != null) {
                    writer.write("<tr>");
                    writer.write("<td>" + player.getName() + "</td>");
                    writer.write("<td>" + player.getPosition().getDescription() + "</td>");
                    writer.write("</tr>");
                }
            }
            writer.write("</table>");
            writer.write("</body>");
            writer.write("</html>");
        }
        System.out.println("Ficheiro HTML gerado com sucesso em: " + outputPath);
    }
}

package pp_8230289_8230125.team;

import com.ppstudios.footballmanager.api.contracts.team.IFormation;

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
 * Represents a team formation.
 * This class provides methods for display and tactical comparison.
 */
public class IFormationClss implements IFormation {
    
    private String formationName;

    /**
     * Constructs a new formation with the given formation name.
     * @param formationName The string representing the formation ("4-3-3", "4-4-2", ...).
     */
    public IFormationClss(String formationName) {
        this.formationName = formationName;
    }

    /**
     * Returns the name of the formation.
     * @return A string representation of the formation.
     */
    @Override
    public String getDisplayName() {
        return this.formationName;
    }

    /**
     * Compares this formation against another and returns a tactical advantage value based on the number of midfielders.
     * @param formation The opponent's formation to compare.
     * @return The difference in the number of midfielders between the two formations.
     * @throws IllegalStateException If the formations are not set.
     */
    @Override
    public int getTacticalAdvantage(IFormation formation) {
        
        if(formation == null || !(formation instanceof IFormationClss)) {
            throw new IllegalStateException("The formations are not set");
        }
        
        String[] myFormation = formationName.split("-");
        String[] opponentFormation = formation.getDisplayName().split("-");

        int myMidfieldersNum = Integer.parseInt(myFormation[1]);
        int opponentMidfieldersNum = Integer.parseInt(opponentFormation[1]);
        
        return myMidfieldersNum - opponentMidfieldersNum;
    }    
}

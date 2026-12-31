
package pp_8230289_8230125.simulation;

/*
* Nome: Pedro Miguel Gonçalves Soares
* Número: 8230289
* Turma: LEI1T3
*
* Nome: Pedro Miguel Vaz Oliveira
* Número: 8230125
* Turma: LEI1T4
*/

/**
 * Enumerates the alternative types of events that can occur immediately after a certain event during a football match, for example goal kick after a missed shoot.
 * These events are bein used to to obtain a more realistic simulation and match flow.
 */
public enum IMatchAlternativeEvents {
    
    DEFAULT,
    PASS,
    SHOOT,
    GOALKICK
}

package pp_8230289_8230125.player;

import com.ppstudios.footballmanager.api.contracts.player.IPlayer;
import com.ppstudios.footballmanager.api.contracts.player.IPlayerPosition;
import com.ppstudios.footballmanager.api.contracts.player.PreferredFoot;
import java.io.IOException;
import java.time.LocalDate;
import java.time.Period;
import org.json.JSONObject;
import java.io.FileWriter;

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
 * Represents a football player with personal information and attributes.
 */
public class IPlayerClss implements IPlayer{
    
    private int ageOfPlayer = 0;
    private final LocalDate actualDate = LocalDate.now();
            
    private String name;
    private LocalDate birthDate;
    private String nationality;
    private String photo;
    private int number;
    private int attrShooting;
    private int attrPassing;
    private int attrStamina;
    private int attrSpeed;
    private float height;
    private float weight;
    
    private IPlayerPosition playerPosition;
    private PreferredFoot preferredFoot;
    
    /**
     * Constructs a new player instance with all required attributes.
     * @param name          Player's name
     * @param birthDate     Player's birth date
     * @param nationality   Player's nationality
     * @param photo         Player's photo
     * @param number        Player's shirt number
     * @param attrShooting  Player's shooting attribute
     * @param attrPassing   Player's passing attribute
     * @param attrStamina   Player's stamina attribute
     * @param attrSpeed     Player's speed attribute 
     * @param height        Player's height 
     * @param weight        Player's weight 
     * @param position      Player's position
     * @param preferredFoot Player's dominant foot
     */
    public IPlayerClss(String name, LocalDate birthDate, String nationality, String photo, int number, int attrShooting, int attrPassing, int attrStamina, int attrSpeed, float height, float weight, IPlayerPosition position, PreferredFoot preferredFoot) {
        this.name = name;
        this.birthDate = birthDate;
        this.nationality = nationality;
        this.photo = photo;
        this.number = number;
        this.attrShooting = attrShooting;
        this.attrPassing = attrPassing;
        this.attrStamina = attrStamina;
        this.attrSpeed = attrSpeed;
        this.height = height;
        this.weight = weight;
        this.playerPosition = position;
        this.preferredFoot = preferredFoot;
    }
    
    /**
     * Calculates the average strength of the player based on their attributes.
     * @return The average beetween speed, stamina, shooting, and passing.
     * @throws UnsupportedOperationException if there is an attribute is invalid.
     */
    public int getPlayerStrenght() {
        int strenght = 0;
        
        if(this.getSpeed() > 0 && this.getStamina() > 0 && this.getShooting() > 0 && this.getPassing() > 0){
            strenght = (this.getSpeed() + this.getStamina() + this.getShooting() + this.getPassing()) / 4;
            return strenght;
        }else{
            throw new UnsupportedOperationException("There is an attribute that is not valid.");
        }
    }
    
    /**
     * Gets the player's name.
     * @return The name of the player.
     */
    @Override
    public String getName() {
        return this.name;
    }

    /**
     * Gets the player's birth date.
     * @return The player's birth date.
     */
    @Override
    public LocalDate getBirthDate() {
        return this.birthDate;
    }

    /**
     * Returns the player's age based on the date.
     * @return Player's age.
     */
    @Override
    public int getAge() {
        if (birthDate == null) {
            return 0;
        }
        
        return Period.between(birthDate, actualDate).getYears();
    }

    /**
     * Gets the player's nationality.
     * @return The nationality of the player.
     */
    @Override
    public String getNationality() {
        return this.nationality;
    }

    /**
     * Sets the player's position.
     * @param ipp The new position to set.
     * @throws IllegalArgumentException if the position is null.
     */
    @Override
    public void setPosition(IPlayerPosition ipp) {
        if (ipp == null) {
            throw new IllegalArgumentException("Player position is null");
        }
        else{
            this.playerPosition = ipp;
        }
    }

    /**
     * Gets the player's photo.
     * @return The path to the photo of the player.
     */
    @Override
    public String getPhoto() {
        return this.photo;
    }

    /**
     * Gets the player's shirt number.
     * @return The shirt number of the player.
     */
    @Override
    public int getNumber() {
        return this.number;
    }

    /**
     * Gets the player's shooting attribute.
     * @return The shooting of the player.
     */
    @Override
    public int getShooting() {
        return this.attrShooting;
    }

    /**
     * Gets the player's passing attribute.
     * @return The passing of the player.
     */
    @Override
    public int getPassing() {
        return this.attrPassing;
    }

    /**
     * Gets the player's stamina attribute.
     * @return The stamina of the player.
     */
    @Override
    public int getStamina() {
        return this.attrStamina;
    }

    /**
     * Gets the player's speed attribute.
     * @return The speed of the player.
     */
    @Override
    public int getSpeed() {
        return this.attrSpeed;
    }

    /**
     * Gets the player's position.
     * @return The position of the player.
     */
    @Override
    public IPlayerPosition getPosition() {
        return this.playerPosition;
    }

    /**
     * Gets the player's height.
     * @return The height of the player.
     */
    @Override
    public float getHeight() {
        return this.height;
    }

    /**
     * Gets the player's weight.
     * @return The weight of the player.
     */
    @Override
    public float getWeight() {
        return this.weight;
    }

    /**
     * Gets the player's preferred foot.
     * @return The preferred foot of the player.
     */
    @Override
    public PreferredFoot getPreferredFoot() {
       return this.preferredFoot;
    }
    
    /**
     * Exports the player data to a JSON file.
     * @throws IOException If an I/O error occurs during file writing.
     */
    @Override
    public void exportToJson() throws IOException {
        
        JSONObject player = new JSONObject();

        player.put("Name", name);
        player.put("BirthDate", birthDate);
        player.put("Nationality", nationality);
        player.put("Photo", photo);
        player.put("Number", number);
        player.put("Shooting", attrShooting);
        player.put("Passing", attrPassing);
        player.put("Stamina", attrStamina);
        player.put("Speed", attrSpeed);
        player.put("Height", height);
        player.put("Weight", weight);
        player.put("Preferred Foot", preferredFoot);
        player.put("Position", playerPosition.getDescription());
        
        try (FileWriter file = new FileWriter(name + "Player.json")) {
            file.write(player.toString(2)); 
        } 
    }   
}

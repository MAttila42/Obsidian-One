package yogibeargame;

/**
 * Class that represents a game record.
 *
 * @author X5TGH1
 */
public class GameRecord {

    private final String name;
    private final int level;
    private final int time;

    /**
     * Constructor for the game record class. It initializes the game record with the given name, level and time.
     * 
     * @param name the name of the player
     * @param level the final level the player reached
     * @param time the time the player was alive or finished the game
     */
    public GameRecord(String name, int level, int time) {
        this.name = name;
        this.level = level;
        this.time = time;
    }
    
    /**
     * Get the name of the player.
     * 
     * @return the name of the player
     */
    public String getName() {
        return this.name;
    }

    /**
     * Get the final level the player reached.
     * 
     * @return the final level the player reached
     */
    public int getLevel() {
        return this.level;
    }

    /**
     * Get the time the player was alive or finished the game.
     * 
     * @return the time the player was alive or finished the Game
     */
    public int getTime() {
        return this.time;
    }

    @Override
    public String toString() {
        int minutes = this.time / 60;
        int seconds = this.time % 60;
        return this.name
                + " finished " + (this.level - 1)
                + " level" + (this.level == 2 ? "" : "s")
                + String.format(" in %02d:%02d", minutes, seconds);
    }
}

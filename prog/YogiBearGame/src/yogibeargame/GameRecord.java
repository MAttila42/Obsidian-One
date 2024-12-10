package yogibeargame;

/**
 *
 * @author X5TGH1
 */
public class GameRecord {

    private final String name;
    private final int level;
    private final int time;

    public GameRecord(String name, int level, int time) {
        this.name = name;
        this.level = level;
        this.time = time;
    }
    
    public String getName() {
        return this.name;
    }

    public int getLevel() {
        return this.level;
    }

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

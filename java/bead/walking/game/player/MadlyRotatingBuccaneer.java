package walking.game.player;

public class MadlyRotatingBuccaneer extends Player {
	private int turnCount;
	
	public MadlyRotatingBuccaneer() {
		super();
		this.turnCount = 0;
	}

	public void turn() {
		for (int i = 0; i < this.turnCount % 4; i++) {
			super.turn();
		}
		this.turnCount++;
	}
}

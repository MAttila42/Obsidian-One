package walking.game;

import walking.game.player.*;

public class WalkingBoardWithPlayers extends WalkingBoard {
	public static final int SCORE_EACH_STEP = 13;
	
	private Player[] players;
	private int round;

	public WalkingBoardWithPlayers(int[][] board, int playerCount) {
		super(board);

		if (playerCount < 2) {
			throw new IllegalArgumentException();
		}

		this.round = 0;
		initPlayers(playerCount);
	}
	
	public WalkingBoardWithPlayers(int size, int playerCount) {
		super(size);

		if (playerCount < 2) {
			throw new IllegalArgumentException();
		}

		this.round = 0;
		initPlayers(playerCount);
	}

	private void initPlayers(int playerCount) {
		this.players = new Player[playerCount];

		this.players[0] = new MadlyRotatingBuccaneer();
		for (int i = 1; i < playerCount; i++) {
			this.players[i] = new Player();
		}
	}

	public int[] walk(int... stepCounts) {
		int value = 0;
		Player player = this.players[this.round];

		for (int i = 0; i < stepCounts.length; i++) {
			player.turn();
			for (int j = 0; j < stepCounts[i]; j++) {
				int score = this.moveAndSet(player.getDirection(), value);
				player.addToScore(score);
				if (value < SCORE_EACH_STEP) {
					value++;
				}
			}
		}

		this.round = (this.round + 1) % this.players.length;

		int[] scores = new int[this.players.length];
		for (int i = 0; i < this.players.length; i++) {
			scores[i] = this.players[i].getScore();
		}
		
		return scores;
	}
}

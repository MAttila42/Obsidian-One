package walking.game;

import walking.game.util.Direction;

public class WalkingBoard {
	public static final int BASE_TILE_SCORE = 3;
	
	private int[][] tiles;
	private int x; // Vertical position
	private int y; // Horizontal position

	public WalkingBoard(int size) {
		this.tiles = new int[size][size];
		this.x = 0;
		this.y = 0;

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				this.tiles[i][j] = BASE_TILE_SCORE;
			}
		}
	}

	public WalkingBoard(int[][] tiles) {
		this.tiles = new int[tiles.length][];
		this.x = 0;
		this.y = 0;
		
		for (int i = 0; i < tiles.length; i++) {
			this.tiles[i] = new int[tiles[i].length];
			for (int j = 0; j < tiles[i].length; j++) {
				this.tiles[i][j] =
					tiles[i][j] > BASE_TILE_SCORE ?
					tiles[i][j] :
					BASE_TILE_SCORE;
			}
		}
	}

	public int[][] getTiles() {
		int[][] temp = new int[this.tiles.length][];
		for (int i = 0; i < this.tiles.length; i++) {
			temp[i] = new int[this.tiles[i].length];
			for (int j = 0; j < this.tiles[i].length; j++) {
				temp[i][j] = this.tiles[i][j];
			}
		}
		return temp;
	}

	public int getX() {
		return this.x;
	}

	public void setX(int value) {
		this.x = value;
	}

	public int getY() {
		return this.y;
	}

	public void setY(int value) {
		this.y = value;
	}

	public int[] getPosition() {
		return new int[] { getX(), getY() };
	}

	public boolean isValidPosition(int x, int y) {
		return
			x >= 0 && x < this.tiles.length &&
			y >= 0 && y < this.tiles[x].length;
	}

	public int getTile(int x, int y) {
		if (!isValidPosition(x, y)) {
			throw new IllegalArgumentException();
		}
		return this.tiles[x][y];
	}

	public static int getXStep(Direction direction) {
		switch (direction) {
			case UP:
				return -1;
			case DOWN:
				return 1;
			default:
				return 0;
		}
	}

	public static int getYStep(Direction direction) {
		switch (direction) {
			case LEFT:
				return -1;
			case RIGHT:
				return 1;
			default:
				return 0;
		}
	}

	public int moveAndSet(Direction direction, int value) {
		int newX = this.x + getXStep(direction);
		int newY = this.y + getYStep(direction);

		if (!isValidPosition(newX, newY)) {
			return 0;
		}

		int oldValue = this.tiles[newX][newY];
		this.tiles[newX][newY] = value;
		setX(newX);
		setY(newY);

		return oldValue;
	}
}

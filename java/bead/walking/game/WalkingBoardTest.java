package walking.game;

import walking.game.util.Direction;

import static check.CheckThat.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.*;
import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import check.*;

public class WalkingBoardTest {
    @ParameterizedTest()
    @CsvSource(textBlock = """
		1
		2
		5
		10
		100
    """)
	public void testSimpleInit(int size) {
		WalkingBoard board = new WalkingBoard(size);
		int[][] tiles = board.getTiles();

		assertEquals(size, tiles.length);
		assertEquals(size, tiles[0].length);

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				assertEquals(WalkingBoard.BASE_TILE_SCORE, tiles[i][j]);
			}
		}
	}

	@ParameterizedTest(name = "[{0}][{1}] == {2}")
	@CsvSource(textBlock = """
		0, 0, 3
		0, 1, 3
		0, 2, 3
		1, 0, 3
		1, 1, 40
		1, 2, 500
		2, 0, 6
		2, 1, 7
		2, 2, 8
		2, 3, 9
	""")
	public void testCustomInit(int x, int y, int expected) {
		int[][] baseTiles = new int[][] {
			{ 0, 1, 2 },
			{ 3, 40, 500 },
			{ 6, 7, 8, 9 }
		};

		WalkingBoard board = new WalkingBoard(baseTiles);
		int[][] tiles = board.getTiles();
		assertEquals(expected, tiles[x][y]);

		baseTiles[x][y] = expected + 1;
		assertEquals(expected, board.getTile(x, y));

		tiles[x][y] = expected + 1;
		assertEquals(expected, board.getTile(x, y));
	}

	@Test
	public void testMoves() {
		int[][] tiles = new int[][] {
			{ 3, 3, 3 },
			{ 10, 40, 500 },
			{ 6, 7, 8, 9 }
		};
		
		WalkingBoard board = new WalkingBoard(tiles);

		// Kiinduló pozíció: (0, 0)
		int value = board.moveAndSet(Direction.DOWN, 1001);
		assertEquals(10, value);
		assertEquals(1, board.getX());
		assertEquals(0, board.getY());
		assertEquals(1001, board.getTile(1, 0));

		value = board.moveAndSet(Direction.DOWN, 1002);
		assertEquals(6, value);
		assertEquals(2, board.getX());
		assertEquals(0, board.getY());
		assertEquals(1002, board.getTile(2, 0));

		value = board.moveAndSet(Direction.RIGHT, 1003);
		assertEquals(7, value);
		assertEquals(2, board.getX());
		assertEquals(1, board.getY());
		assertEquals(1003, board.getTile(2, 1));

		value = board.moveAndSet(Direction.RIGHT, 1004);
		assertEquals(8, value);
		assertEquals(2, board.getX());
		assertEquals(2, board.getY());
		assertEquals(1004, board.getTile(2, 2));

		value = board.moveAndSet(Direction.RIGHT, 1005);
		assertEquals(9, value);
		assertEquals(2, board.getX());
		assertEquals(3, board.getY());
		assertEquals(1005, board.getTile(2, 3));

		value = board.moveAndSet(Direction.UP, 1006); // Tábláról kilépés próba
		assertEquals(0, value);
		assertEquals(2, board.getX());
		assertEquals(3, board.getY());
		assertEquals(1005, board.getTile(2, 3));

		value = board.moveAndSet(Direction.LEFT, 1007);
		assertEquals(1004, value);
		assertEquals(2, board.getX());
		assertEquals(2, board.getY());
		assertEquals(1007, board.getTile(2, 2));
	}
}

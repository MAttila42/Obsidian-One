package walking.game;

import static check.CheckThat.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.condition.*;
import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import check.*;

public class WalkingBoardWithPlayersTest {
	@Test
	public void walk1() {
		WalkingBoardWithPlayers board = new WalkingBoardWithPlayers(3, 2);
		
		board.walk(1, 2);
		board.walk(1, 2);
		board.walk(2);
		board.walk(2);
		board.walk(1);
		int[] scores = board.walk(1);

		int[][] expectedBoard = new int[][] {
			{3, 1, 2},
			{0, 3, 1},
			{1, 0, 2}
		};
		int[] expectedScores = new int[] {12, 9};

		assertArrayEquals(expectedBoard, board.getTiles());
		assertArrayEquals(expectedScores, scores);
	}

	@Test
	public void walk2() {
		WalkingBoardWithPlayers board = new WalkingBoardWithPlayers(3, 3);

		board.walk(3, 2, 1);
		board.walk(3, 2, 1);
		board.walk(3, 2, 1);
		board.walk(1);
		board.walk(1);
		board.walk(1);
		board.walk(2);
		board.walk(2);
		int[] scores = board.walk(2);

		int[][] expectedBoard = new int[][] {
			{3, 0, 0},
			{3, 0, 3},
			{3, 1, 0}
		};
		int[] expectedScores = new int[] {14, 16, 14};

		assertArrayEquals(expectedBoard, board.getTiles());
		assertArrayEquals(expectedScores, scores);
	}
}

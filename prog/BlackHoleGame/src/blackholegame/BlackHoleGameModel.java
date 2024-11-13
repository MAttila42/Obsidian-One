package blackholegame;

import java.awt.Color;
import java.util.ArrayList;

/**
 * Model class to manage the game state
 *
 * @author X5TGH1
 */
public class BlackHoleGameModel {

    private final Cell[][] cells;
    private final int[] scores;
    private final ArrayList<Destination> destinations;

    private int currentPlayer;
    private Spacecraft selected;

    /**
     * Constructor for the game model
     * 
     * @param size the size of the board
     */
    public BlackHoleGameModel(int size) {
        this.cells = new Cell[size][size];
        this.scores = new int[2];
        this.destinations = new ArrayList<>();
        this.currentPlayer = 0;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Cell cell;
                if (i == j && i == size / 2) {
                    cell = new BlackHole();
                } else if (i == j) {
                    cell = new Spacecraft(new Color(230, 30, 30), 0);
                } else if (i == -(j - size + 1)) {
                    cell = new Spacecraft(new Color(30, 30, 200), 1);
                } else {
                    cell = new Empty();
                }
                cells[i][j] = cell;
            }
        }
    }

    /**
     * Get the cell at the given coordinates
     * 
     * @param x the x coordinate
     * @param y the y coordinate
     * @return the cell at the given coordinates
     */
    public Cell getCell(int x, int y) {
        if (this.cells[x][y] != this.selected) {
            for (Destination destination : this.destinations) {
                if (destination.getX() == x && destination.getY() == y) {
                    return destination;
                }
            }
        }
        return this.cells[x][y];
    }

    /**
     * Get the size of the board
     * 
     * @return the size of the board
     */
    public int getSize() {
        return this.cells.length;
    }

    /**
     * Get the current player
     * 
     * @return the current player
     */
    public int getCurrentPlayer() {
        return this.currentPlayer;
    }

    /**
     * Check if the given cell is enabled (aka clickable) when the cell is a destination
     * 
     * @param cell a destination cell
     * @return true if the cell is enabled, false otherwise
     */
    public boolean isCellEnabled(Destination cell) {
        return true;
    }

    /**
     * Check if the given cell is enabled (aka clickable) when the cell is a spacecraft
     * 
     * @param spacecraft a spacecraft cell
     * @return true if the cell is enabled, false otherwise
     */
    public boolean isCellEnabled(Spacecraft spacecraft) {
        return spacecraft.getOwner() == this.currentPlayer;
    }

    /**
     * Check if the given cell is enabled (aka clickable) when the cell is empty
     * 
     * @param cell an empty cell
     * @return true if the cell is enabled, false otherwise
     */
    public boolean isCellEnabled(Cell cell) {
        return false;
    }

    /**
     * Handle a click on a destination cell
     * 
     * @param destination the destination cell that was clicked
     */
    public void clickCell(Destination destination) {
        this.destinations.clear();
        moveTo(destination);
        this.selected = null;
        this.currentPlayer = (this.currentPlayer + 1) % 2;
    }

    /**
     * Handle a click on a spacecraft cell
     * 
     * @param spacecraft the spacecraft cell that was clicked
     */
    public void clickCell(Spacecraft spacecraft) {
        this.selected = spacecraft;
        this.destinations.clear();
        calculateDestinations(spacecraft);
    }

    /**
     * Determine the winner of the game
     * 
     * @return the winner of the game, or -1 if there is no winner yet
     */
    public int getWinner() {
        if (scores[0] == this.cells.length / 2) {
            return 0;
        }
        if (scores[1] == this.cells.length / 2) {
            return 1;
        } else {
            return -1;
        }
    }

    private void calculateDestinations(Spacecraft spacecraft) {
        int[] coords = getCellCoordinates(spacecraft);
        int x;
        int y;
        int boardSize = this.cells.length - 1;
        int middle = boardSize / 2;
        
        x = coords[0];
        y = coords[1];
        while (x > 0) {
            x--;
            Cell cell = this.cells[x][y];
            if (x == middle && y == middle) {
                break;
            }
            if (cell.isBlocking()) {
                x++;
                break;
            }
        }
        this.destinations.add(new Destination(x, y));

        x = coords[0];
        y = coords[1];
        while (x < boardSize) {
            x++;
            Cell cell = this.cells[x][y];
            if (x == middle && y == middle) {
                break;
            }
            if (cell.isBlocking()) {
                x--;
                break;
            }
        }
        this.destinations.add(new Destination(x, y));

        x = coords[0];
        y = coords[1];
        while (y > 0) {
            y--;
            Cell cell = this.cells[x][y];
            if (x == middle && y == middle) {
                break;
            }
            if (cell.isBlocking()) {
                y++;
                break;
            }
        }
        this.destinations.add(new Destination(x, y));

        x = coords[0];
        y = coords[1];
        while (y < boardSize) {
            y++;
            Cell cell = this.cells[x][y];
            if (x == middle && y == middle) {
                break;
            }
            if (cell.isBlocking()) {
                y--;
                break;
            }
        }
        this.destinations.add(new Destination(x, y));
    }

    private int[] getCellCoordinates(Cell cell) {
        for (int x = 0; x < this.cells.length; x++) {
            for (int y = 0; y < this.cells[x].length; y++) {
                if (this.cells[x][y] == cell) {
                    return new int[]{x, y};
                }
            }
        }
        return null;
    }

    private void moveTo(Destination destination) {
        int boardSize = this.cells.length - 1;
        int middle = boardSize / 2;
        int dx = destination.getX();
        int dy = destination.getY();
        int[] coords = getCellCoordinates(this.selected);

        this.cells[coords[0]][coords[1]] = new Empty();
        if (dx == middle && dy == middle) {
            this.scores[this.currentPlayer]++;
        } else {
            this.cells[dx][dy] = this.selected;
        }
    }
}

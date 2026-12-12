package edu.io;

import java.util.Objects;

import edu.io.token.EmptyToken;
import edu.io.token.Token;

public final class Board {
    private final int size;
    private final Token[][] grid;

    public record Coords(int col, int row) {
    }

    public Board(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Board size must be at least 1.");
        }

        this.size = size;
        this.grid = new Token[size][size];
        clean();
    }

    public Board() {
        this(8);
    }

    public int size() {
        return size;
    }

    public void clean() {
        Token emptyToken = new EmptyToken();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                grid[row][col] = emptyToken;
            }
        }
    }

    private void validateCoordinates(int col, int row) {
        if (row < 0 || row >= size) {
            throw new IllegalArgumentException("Row must be less than size.");
        }
        if (col < 0 || col >= size) {
            throw new IllegalArgumentException("Column must be less than size.");
        }
    }

    public void placeToken(int col, int row, Token token) {
        validateCoordinates(col, row);

        grid[row][col] = Objects.requireNonNull(token, "Token cannot be null.");
    }

    public Token peekToken(int col, int row) {
        validateCoordinates(col, row);

        return grid[row][col];
    }

    public Coords getAvailableSquare() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (grid[row][col] instanceof EmptyToken) {
                    return new Coords(col, row);
                }
            }
        }

        throw new IllegalStateException("No available square on the board.");
    }

    public void display() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                System.out.print(grid[row][col]);
            }
            System.out.println();
        }
    }
}

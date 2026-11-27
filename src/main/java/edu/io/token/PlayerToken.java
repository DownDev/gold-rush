package edu.io.token;

import edu.io.Board;
import edu.io.Board.Coords;

public class PlayerToken extends Token {
    private final Board board;
    private int col;
    private int row;

    public enum Move {
        NONE,
        LEFT,
        RIGHT,
        UP,
        DOWN,
    }

    public PlayerToken(Board board, int col, int row) {
        super(Label.PLAYER_TOKEN_LABEL);
        this.board = board;
        this.col = col;
        this.row = row;
        board.placeToken(col, row, this);
    }

    public PlayerToken(Board board) {
        this(board, 0, 0);
    }

    public void move(Move dir) {
        int newCol = col;
        int newRow = row;

        switch (dir) {
            case LEFT -> newCol -= 1;
            case RIGHT -> newCol += 1;
            case UP -> newRow -= 1;
            case DOWN -> newRow += 1;
            case NONE -> {
                return;
            }
        }

        if (newCol < 0 || newCol >= board.size() || newRow < 0 || newRow >= board.size()) {
            throw new IllegalArgumentException("Cannot move outside the board");
        }

        board.placeToken(col, row, new EmptyToken());
        col = newCol;
        row = newRow;
        board.placeToken(col, row, this);
    }

    public Coords pos() {
        return new Coords(col, row);
    }
}

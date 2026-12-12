package edu.io.token;

import java.util.Objects;

import edu.io.Board;
import edu.io.Board.Coords;
import edu.io.Player;

public class PlayerToken extends Token {
    private final Player player;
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

    public PlayerToken(Player player, Board board) {
        super(Label.PLAYER_TOKEN_LABEL);
        this.player = Objects.requireNonNull(player, "Player cannot be null.");
        this.board = Objects.requireNonNull(board, "Board cannot be null.");

        Coords square = board.getAvailableSquare();
        this.col = square.col();
        this.row = square.row();
        board.placeToken(col, row, this);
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

        player.interactWithToken(board.peekToken(newCol, newRow));

        board.placeToken(col, row, new EmptyToken());
        col = newCol;
        row = newRow;
        board.placeToken(col, row, this);
    }

    public Coords pos() {
        return new Coords(col, row);
    }
}

package edu.io;

import java.util.Objects;
import java.util.Scanner;

import edu.io.token.PlayerToken;

public class Game {
    private final Board board;
    private Player player;

    public Game() {
        this(new Board());
    }

    public Game(Board board) {
        this.board = Objects.requireNonNull(board, "Board cannot be null.");
    }

    public void join(Player player) {
        Objects.requireNonNull(player, "Player cannot be null.");
        Board.Coords start = board.placeForPlayer();
        player.assignToken(new PlayerToken(board, start.col(), start.row()));
        this.player = player;
    }

    public void start() {
        if (player == null) {
            throw new IllegalStateException("No player has joined the game.");
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            board.display();
            System.out.print("Move (w/a/s/d, q to quit): ");

            if (!scanner.hasNextLine()) {
                return;
            }
            String input = scanner.nextLine().trim().toLowerCase();

            PlayerToken.Move move;
            switch (input) {
                case "w" -> move = PlayerToken.Move.UP;
                case "s" -> move = PlayerToken.Move.DOWN;
                case "a" -> move = PlayerToken.Move.LEFT;
                case "d" -> move = PlayerToken.Move.RIGHT;
                case "q" -> {
                    return;
                }
                default -> {
                    System.out.println("Unknown command: " + input);
                    continue;
                }
            }

            try {
                player.token().move(move);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

package edu.io;

import edu.io.token.GoldToken;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();

        board.placeToken(2, 3, new GoldToken());
        board.placeToken(5, 6, new GoldToken());

        Game game = new Game(board);
        game.join(new Player());
        game.start();
    }
}

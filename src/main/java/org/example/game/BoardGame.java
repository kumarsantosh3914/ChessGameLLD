package org.example.game;

import org.example.models.Board.Board;
import org.example.models.Players.Player;
import org.example.models.pieces.Move;

import java.util.Queue;

public abstract class BoardGame {
    protected final Board board;
    protected final Queue<Player> players;

    protected BoardGame(Board board, Queue<Player> players) {
        this.board = board;
        this.players = players;
    }

    public abstract void showBoard();

    public abstract boolean isGameOver();

    public void StartGame() throws Exception {
        while(true) {
            Player current = players.poll(); // get the current player
            // take a move decision
            Move move = current.makeMove();
            if(move == null) {
                throw new Exception("Invalid move");
            }

            this.board.applyMove(move);
            if(isGameOver()) {
                System.out.println("Game over");
                System.out.println(current.getName() + " wins");
                break;
            }
            players.add(current);
        }
    }
}

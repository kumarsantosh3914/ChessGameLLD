package org.example.game;

import org.example.Helpers.Color;
import org.example.models.Board.ChessBoard;
import org.example.models.Players.ChessPlayer;
import org.example.models.Players.PlayerFactory;

public class GameFactory {

    public static ChessGame createChessGame() {
        ChessBoard board = new ChessBoard();
        ChessPlayer p1 = PlayerFactory.createPlayer("Alice", Color.WHITE, board);
        ChessPlayer p2 = PlayerFactory.createPlayer("Bob", Color.BLACK, board);
        return new ChessGame(board, p1, p2);
    }
}

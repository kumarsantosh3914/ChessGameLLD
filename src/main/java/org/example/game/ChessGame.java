package org.example.game;

import org.example.models.Board.ChessBoard;
import org.example.models.Players.ChessPlayer;
import org.example.models.pieces.PieceName;

import java.util.ArrayDeque;
import java.util.Arrays;

public class ChessGame extends BoardGame {

    private final ChessPlayer player1;
    private final ChessPlayer player2;

    public ChessGame(ChessBoard board, ChessPlayer p1, ChessPlayer p2) {
        super(board, new ArrayDeque<>(Arrays.asList(p1, p2)));
        this.player1 = p1;
        this.player2 = p2;
        BoardFactory.prepareBoardByPlacingPieces(board);
    }

    @Override
    public void showBoard() {
        this.board.display();
    }

    @Override
    public boolean isGameOver() {
        boolean isWhiteKingDead = player1.getPiece(PieceName.KING).isKilled();
        boolean isBlackKingDead = player2.getPiece(PieceName.KING).isKilled();

        return isWhiteKingDead || isBlackKingDead;
    }

    private void initBoard() {

    }
}

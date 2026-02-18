package org.example.models.Players;

import org.example.models.Board.ChessBoard;
import org.example.models.pieces.ChessPiece;
import org.example.models.pieces.PieceName;

import java.util.Map;

public abstract class ChessPlayer extends Player {

    private final Map<PieceName, ChessPiece> piece;
    private final ChessBoard board;

    public ChessPlayer(String name, Map<PieceName, ChessPiece> piece, ChessBoard board) {
        super(name);
        this.piece = piece;
        this.board = board;
    }

    public Map<PieceName, ChessPiece> getPiece() {
        return piece;
    }

    public ChessBoard getBoard() {
        return board;
    }

    public ChessPiece getPiece(PieceName pieceName) {
        if(!piece.containsKey(pieceName) && piece.get(pieceName).isKilled()) {
            piece.remove(pieceName); // Lazy deletion
        }

        if(!piece.containsKey(pieceName)) {
            throw new IllegalArgumentException("Piece not found");
        }

        return piece.get(pieceName);
    }
}

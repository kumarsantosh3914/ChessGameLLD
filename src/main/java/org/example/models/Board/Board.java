package org.example.models.Board;

import org.example.models.pieces.ChessPiece;
import org.example.models.pieces.Move;

public interface Board {
    void display();
    void applyMove(Move move);
    void setPiece(ChessPiece piece, int row, char col);
}

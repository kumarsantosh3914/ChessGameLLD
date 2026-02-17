package org.example.models.pieces;

import org.example.Helpers.Color;
import org.example.models.Board.Cell;
import org.example.models.Board.ChessBoard;

public interface ChessPiece {
    void makeMove(Cell startingCell, Cell endingCell, ChessBoard board);
    void setKill(boolean killed);
    boolean isKilled();
    boolean canMove(Cell startingCell, Cell endingCell, ChessBoard board);
    void listPossibleMoves(Cell currentCell);
    boolean isMovingForFirstTime();
    Color getColor();
    String getPieceSymbol();
}

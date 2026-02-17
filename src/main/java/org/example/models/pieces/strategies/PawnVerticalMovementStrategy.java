package org.example.models.pieces.strategies;

import org.example.models.Board.Cell;
import org.example.models.Board.ChessBoard;

public class PawnVerticalMovementStrategy implements MovementStrategy {

    @Override
    public boolean canMove(Cell start, Cell end, ChessBoard board) {
        return false;
    }
}

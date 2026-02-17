package org.example.models.pieces.strategies;

import org.example.models.Board.Cell;
import org.example.models.Board.ChessBoard;

public class HorizontalMovementStrategy implements MovementStrategy {

    @Override
    public boolean canMove(Cell start, Cell end, ChessBoard board) {
        if(start.getX() != end.getX()) {
            return false;
        }

        int step = (end.getY() > start.getY()) ? 1 : -1; // determine the direction of the movement
        int currentColumn = start.getY() + step;

        while(currentColumn != end.getY() && currentColumn >= 0 && currentColumn < 8) {
            if(board.getBoard().get(start.getX()).get(currentColumn - 'a').hasPiece()) {
                return false;
            }
            currentColumn += step;
        }

        return !end.hasPiece() || end.getPiece().get().getColor() != start.getPiece().get().getColor();
    }
}

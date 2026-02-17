package org.example.models.pieces;

import org.example.Helpers.Color;
import org.example.exceptions.InvalidPieceMoveException;
import org.example.models.Board.Cell;
import org.example.models.Board.ChessBoard;
import org.example.models.pieces.strategies.HorizontalMovementStrategy;
import org.example.models.pieces.strategies.VerticalMovementStrategy;

import java.util.Arrays;

public class Rook extends Piece implements ChessPiece {

    public Rook(PieceName name, Color color, String symbol) {
        super(name, color, symbol);
        this.movementStrategies = Arrays.asList(new VerticalMovementStrategy(), new HorizontalMovementStrategy());
    }

    @Override
    public void setKill(boolean killed) {

    }

    @Override
    public boolean canMove(Cell startingCell, Cell endingCell, ChessBoard board) {
        if(super.canMove(startingCell, endingCell, board)) {
            return true;
        }

        throw new InvalidPieceMoveException("Invalid move for Rook");
    }

    @Override
    public void listPossibleMoves(Cell currentCell) {

    }
}

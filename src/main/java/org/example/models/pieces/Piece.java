package org.example.models.pieces;

import org.example.Helpers.Color;
import org.example.Helpers.Direction;
import org.example.models.Board.Cell;
import org.example.models.Board.ChessBoard;
import org.example.models.pieces.strategies.MovementStrategy;

import java.util.ArrayList;
import java.util.List;

public abstract class Piece {
    private final PieceName pieceName;
    private final String pieceSymbol;
    private final Color color;
    protected boolean killed;
    private List<Move> movesDone;
    protected List<MovementStrategy> movementStrategies;

    public Piece(PieceName name, Color color, String symbol) {
        this.killed = false;
        this.pieceName = name;
        this.color = color;
        this.movesDone = new ArrayList<>();
        this.pieceSymbol = symbol;
    }

    public PieceName getPieceName() {
        return pieceName;
    }

    public boolean isMovingForFirstTime() {
        return movesDone.isEmpty();
    }

    public Color getColor() {
        return color;
    }

    public String getColorSymbol() {
        return (this.getColor().equals(Color.BLACK)) ? "B" : "W";
    }

    public String getPieceSymbol() {
        return this.pieceSymbol;
    }

    public boolean isKilled() {
        return killed;
    }

    public void makeMove(Cell startingCell, Cell endingCell, ChessBoard board) {
        // we should remove the piece from the current cell
        ChessPiece currentPiece = startingCell.getPiece().get();
        startingCell.removePiece();

        // we should add the piece to the ending cell and if there was a piece on the ending cell we should kill it
        if(endingCell.getPiece().isPresent()) {
            ChessPiece endingPiece = endingCell.getPiece().get();
            endingPiece.setKill(true);
        }
        endingCell.setPiece(currentPiece);
    }

    protected boolean canMove(Cell start, Cell end, ChessBoard board) {
        return movementStrategies.stream().anyMatch(startegy -> startegy.canMove(start, end, board));
    }

    protected boolean isMovingDiagonally(Cell startingCell, Cell endingCell) {
        return startingCell.getHorizontalDistance(endingCell) == 1 && startingCell.getVerticalDistance(endingCell) == 1;
    }

    protected boolean isMovingHorizontally(Cell startingCell, Cell endingCell) {
        return startingCell.getHorizontalDistance(endingCell) == 1 && startingCell.getVerticalDistance(endingCell) == 0;
    }

    protected boolean isMovingVertically(Cell startingCell, Cell endingCell) {
        return startingCell.getHorizontalDistance(endingCell) == 0 && startingCell.getVerticalDistance(endingCell) == 1;
    }

    protected Direction getMovementDirection(Cell startingCell, Cell endingCell) {
        int x = endingCell.getX() - startingCell.getX();
        int y = endingCell.getY() - startingCell.getY();

        if(x == 0 && y == 0) {
            return Direction.NONE;
        }

        if(x == 0) {
            return y > 0 ? Direction.FORWARD_Y : Direction.BACKWARD_X;
        }

        if(y == 0) {
            return x > 0 ? Direction.FORWARD_X : Direction.BACKWARD_X;
        }

        if(x == 1 && y == 1) {
            return Direction.DIAGONAL_BACKWARD_RIGHT;
        }

        if(x == 1 && y == -1) {
            return Direction.DIAGONAL_BACKWARD_RIGHT;
        }

        if(x == -1 && y == 1) {
            return Direction.DIAGONAL_FORWARD_LEFT;
        }

        if(x == -1 && y == -1) {
            return Direction.DIAGONAL_BACKWARD_LEFT;
        }

        return Direction.NONE;
    }
}

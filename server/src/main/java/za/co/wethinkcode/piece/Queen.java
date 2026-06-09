package za.co.wethinkcode.piece;

import za.co.wethinkcode.board.Position;

public class Queen extends Piece{

    public Queen(Piece_Colour color, Position pos) {
        super(Piece_Type.QUEEN,9,color,pos);
    }

    @Override
    public boolean move(Position pos) {
        if (validateBishop(pos) && validateRookMove(pos)) {
            capturePosition(pos);
            return true;
        }
        return false;
    }
}

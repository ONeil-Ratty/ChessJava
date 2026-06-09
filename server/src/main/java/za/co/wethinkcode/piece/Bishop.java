package za.co.wethinkcode.piece;

import za.co.wethinkcode.board.Position;

public class Bishop extends Piece{

    public Bishop(Piece_Colour color, Position pos) {
        super(Piece_Type.BISHOP,3,color,pos);
    }

    @Override
    public boolean move(Position pos) {
        if (validateBishop(pos)) {
            capturePosition(pos);
            return true;
        }

        return false;
    }
}

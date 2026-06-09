package za.co.wethinkcode.piece;

import za.co.wethinkcode.board.Position;

public class Pawn extends Piece{



    public Pawn(Piece_Colour color, Position pos) {
        super(Piece_Type.PAWN,1,color,pos);
    }

    @Override
    public boolean move(Position pos) {

        if (validatePawnMove(pos)) {
            capturePosition(pos);
            return true;
        }
        return false;
    }
}

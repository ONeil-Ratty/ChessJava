package za.co.wethinkcode.piece;

import za.co.wethinkcode.board.Position;

public class Rook extends Piece{

    public Rook(Piece_Colour color, Position pos) {
        super(Piece_Type.ROOK,5,color,pos);
    }

    @Override
    public boolean move(Position pos) {
        if (validateRookMove(pos)) {
            capturePosition(pos);
            return true;
        }
        return false;
    }
}

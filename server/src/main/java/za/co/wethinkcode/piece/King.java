package za.co.wethinkcode.piece;

import za.co.wethinkcode.board.Position;

public class King extends Piece{

    public King(Piece_Colour color, Position pos) {
        super(Piece_Type.KING,1000,color,pos);
    }

    @Override
    public boolean move(Position pos) {

        if (validateKingMove(pos)) {
            capturePosition(pos);
            return true;
        }

        return false;
    }
}

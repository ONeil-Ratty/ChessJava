package za.co.wethinkcode.piece;

import za.co.wethinkcode.board.Position;

public class Knight extends Piece{

    public Knight(Piece_Colour color, Position pos) {
        super(Piece_Type.KNIGHT,3,color,pos);
    }

    @Override
    public boolean move(Position pos) {
        return false;
    }
}

package za.co.wethinkcode.piece;

import za.co.wethinkcode.board.Position;

public class Empty extends Piece{

    public Empty(Position pos) {
        super(Piece_Type.EMPTY,0,Piece_Colour.NONE,pos);
    }

    @Override
    public boolean move(Position pos) {
        return false;
    }
}

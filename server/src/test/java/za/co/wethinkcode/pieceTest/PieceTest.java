package za.co.wethinkcode.pieceTest;

// JUnit testing modules
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.board.Board;
import za.co.wethinkcode.piece.Piece_Colour;
import za.co.wethinkcode.player.Black;
import za.co.wethinkcode.player.Player;
import za.co.wethinkcode.player.White;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class PieceTest {

    @Test
    public void testSelectedPieceColourBLACK() {
        new Board();
        Piece_Colour selected_piece_color =  Objects.requireNonNull(Board.selectPiece("a2")).getColour();
        assertEquals(Piece_Colour.WHITE, selected_piece_color);
    }

    @Test
    public void testSelectedPieceColourWHITE() {
        new Board();
        Piece_Colour selected_piece_color =  Objects.requireNonNull(Board.selectPiece("a2")).getColour();
        assertEquals(Piece_Colour.WHITE, selected_piece_color);

    }

    @Test
    public void testSelectedPieceColourWithPlayerBLACK(){
        new Board();
        Piece_Colour selected_piece_color =  Objects.requireNonNull(Board.selectPiece("a7")).getColour();
        assertEquals(Piece_Colour.BLACK, selected_piece_color);

        Player black_player = new Black();
        Piece_Colour player_colour = black_player.getColour();

        assertEquals(player_colour,selected_piece_color);

    }

    @Test
    public void testSelectedPieceColourWithPlayerWHITE() {
        new Board();
        Piece_Colour selected_piece_color =  Objects.requireNonNull(Board.selectPiece("a2")).getColour();
        assertEquals(Piece_Colour.WHITE, selected_piece_color);

        Player white_player = new White();
        Piece_Colour player_colour = white_player.getColour();

        assertEquals(player_colour,selected_piece_color);
    }
}

package za.co.wethinkcode.playerTest;

// Junit Testing Modules
import org.junit.jupiter.api.Test;


import za.co.wethinkcode.piece.Piece_Colour;
import za.co.wethinkcode.player.Black;
import za.co.wethinkcode.player.Player;
import za.co.wethinkcode.player.White;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class PlayerTest {

    @Test
    public void createWhitePlayer(){
        Player white_player = new White();
        assertEquals(Piece_Colour.WHITE,white_player.getColour());

    }

    @Test
    public void createBlackPlayer(){
        Player black_player = new Black();
        assertEquals(Piece_Colour.BLACK,black_player.getColour());

    }

}

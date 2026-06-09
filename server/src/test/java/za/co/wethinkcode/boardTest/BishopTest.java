package za.co.wethinkcode.boardTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.board.Board;
import za.co.wethinkcode.board.Position;

import java.nio.ByteBuffer;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class BishopTest {
    @Test
    public void BishopCaptureUPRIGHTFALSE(){
        new Board();
        String new_fen = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertFalse(Objects.requireNonNull(Board.selectPiece("c1")).move(new Position(3, 1)));
    }

    @Test
    public void BishopCaptureUPRIGHTTRUE(){
        new Board();
        String new_fen = "rnbqkbnr/pppepppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertTrue(Objects.requireNonNull(Board.selectPiece("c1")).move(new Position(3, 1)));
    }

    @Test
    public void BishopCaptureDOWNRIGHTFALSE(){
        new Board();
        String new_fen = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertFalse(Objects.requireNonNull(Board.selectPiece("c1")).move(new Position(3, -1)));
    }

    @Test
    public void BishopCaptureDOWNLEFTFALSE(){
        new Board();
        String new_fen = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertFalse(Objects.requireNonNull(Board.selectPiece("c1")).move(new Position(3, -1)));
    }


}

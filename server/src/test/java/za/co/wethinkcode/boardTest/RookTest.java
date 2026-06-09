package za.co.wethinkcode.boardTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.board.Board;
import za.co.wethinkcode.board.Position;

import java.nio.ByteBuffer;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class RookTest {
    @BeforeEach
    public void removePieces() {

        // clears board to avoid test bleed
        Board.piecePositionHashMap.clear();
    }

    @Test
    public void RookCaptureDownFALSE(){
        new Board();
        String new_fen = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertFalse(Objects.requireNonNull(Board.selectPiece("a1")).move(new Position(0, -2)));
    }

    @Test
    public void RookCaptureUPFALSE(){
        new Board();
        String new_fen = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertFalse(Objects.requireNonNull(Board.selectPiece("a1")).move(new Position(0, 1)));
    }

    @Test
    public void RookCaptureUPTRUE(){
        new Board();
        String new_fen = "rnbqkbnr/eppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertTrue(Objects.requireNonNull(Board.selectPiece("a1")).move(new Position(0, 1)));
        Board.displayPieces();
    }

    @Test
    public void RookCaptureDiagonalFALSE(){
        new Board();
        String new_fen = "rnbqkbnr/eppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertFalse(Objects.requireNonNull(Board.selectPiece("a1")).move(new Position(1, 1)));
    }


    @Test
    public void RookCapturePawnUpTRUE(){
        new Board();
        String new_fen = "rnbqkbnr/eppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertTrue(Objects.requireNonNull(Board.selectPiece("a1")).move(new Position(0, 6)));
        Board.displayPieces();
    }

    @Test
    public void RookCapturePawnDownTRUE(){
        new Board();
        String new_fen = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/ePPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertTrue(Objects.requireNonNull(Board.selectPiece("a8")).move(new Position(0, 1)));
        Board.displayPieces();
    }
}

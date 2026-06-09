package za.co.wethinkcode.boardTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.board.Board;
import za.co.wethinkcode.board.Position;
import za.co.wethinkcode.piece.Piece;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;


public class KingTest {

    @BeforeEach
    public void removePieces() {

        // clears board to avoid test bleed
        Board.piecePositionHashMap.clear();
    }

    @Test
    public void CapturePieceKingUpTRUE() {
        new Board();
        String new_fen = "rnbqkbnr/ppppPppp/eeeeeeee/eeeeeeee/eePeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertTrue(Objects.requireNonNull(Board.selectPiece("e1")).move(new Position(4, 1)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void CapturePieceKingUpFALSE() {
        new Board();
        String new_fen = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/eePeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertFalse(Objects.requireNonNull(Board.selectPiece("e1")).move(new Position(4, 1)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void CapturePieceKingDownTRUE() {
        new Board();
        String new_fen = "rnbqebnr/pppppppp/eePeeeee/eekeeeee/eeeeeeee/eeeeeeee/PePPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertTrue(Objects.requireNonNull(Board.selectPiece("c4")).move(new Position(2, 2)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void CapturePieceKingUpKingFALSE() {
        new Board();
        String new_fen = "rnbqkbnr/ppppKppp/eeeeeeee/eeeeeeee/eePeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertFalse(Objects.requireNonNull(Board.selectPiece("e1")).move(new Position(4, 1)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

}

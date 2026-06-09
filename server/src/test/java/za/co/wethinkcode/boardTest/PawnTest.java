package za.co.wethinkcode.boardTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.co.wethinkcode.board.Board;
import za.co.wethinkcode.board.Position;
import za.co.wethinkcode.piece.Piece;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class PawnTest {
    @BeforeEach
    public void removePieces() {

        // clears board to avoid test bleed
        Board.piecePositionHashMap.clear();
    }

    @Test
    public void CountAmountOfPiecesOnBoard(){

        // Populates the board and counts the hashmap key,value pairs
        new Board();
        assertEquals(64,Board.piecePositionHashMap.size());
    }


    @Test
    public void updateFen() {

        // check for checking if the pieces have been updated based of a FEN string, used for debugging purposes
        String new_fen = "rnbqkbnr/pepppppp/epeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        Board.displayPieces();
    }

    @Test
    public void selectPiece(){

        // Selects and returns piece off of the board
        new Board();
        Piece selected_piece = Board.selectPiece("a2");
        assertNotNull(selected_piece);
    }


    @Test
    public void MovePawn() {
        new Board();
        Objects.requireNonNull(Board.selectPiece("c2")).move(new Position(2,2));
        Board.displayPieces();
    }

    @Test
    public void MovePawnAtStartOneSpotTRUE() {
        new Board();
        assertTrue(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(1, 2)));
        Board.displayPieces();
    }

    @Test
    public void MovePawnAtStartTwoSpotsTRUE() {
        new Board();
        assertTrue(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(1, 3)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void MovePawnAtStartThreeSpotsFALSE() {
        new Board();
        assertFalse(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(1, 4)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }
    @Test
    public void MovePawnInvalidMoveFALSE(){
        new Board();
        assertFalse(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(6, 4)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void MovePawnFromStartToPostionThenOneMoreTRUE(){
        new Board();
        assertTrue(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(1, 2)));
        assertTrue(Objects.requireNonNull(Board.selectPiece("b3")).move(new Position(1, 3)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void MovePawnFromStartToPostionThenOneMoreThenOneMoreTRUE(){
        new Board();
        assertTrue(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(1, 2)));
        assertTrue(Objects.requireNonNull(Board.selectPiece("b3")).move(new Position(1, 3)));
        assertTrue(Objects.requireNonNull(Board.selectPiece("b4")).move(new Position(1, 4)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void PawnCaptureDiagonallyRightTRUE(){
        new Board();
        String new_fen = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/eePeeeee/eeeeeeee/PPePPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertTrue(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(1, 2)));
        assertTrue(Objects.requireNonNull(Board.selectPiece("b3")).move(new Position(1, 3)));
        assertTrue(Objects.requireNonNull(Board.selectPiece("b4")).move(new Position(2, 4)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void PawnCaptureDiagonallyLeftTRUE(){
        new Board();
        String new_fen = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/Peeeeeee/eeeeeeee/ePPPPPPP/RNBQKBNR";
        Board.updatePiece_position(new_fen);
        assertTrue(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(1, 2)));
        assertTrue(Objects.requireNonNull(Board.selectPiece("b3")).move(new Position(1, 3)));
        assertTrue(Objects.requireNonNull(Board.selectPiece("b4")).move(new Position(0, 4)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void PawnCaptureDiagonallyLeftFALSE(){
        new Board();
        assertTrue(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(1, 2)));
        assertTrue(Objects.requireNonNull(Board.selectPiece("b3")).move(new Position(1, 3)));
        assertFalse(Objects.requireNonNull(Board.selectPiece("b4")).move(new Position(0, 4)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }

    @Test
    public void PawnCaptureDiagonallyRightFALSE(){
        new Board();
        assertTrue(Objects.requireNonNull(Board.selectPiece("b2")).move(new Position(1, 2)));
        assertTrue(Objects.requireNonNull(Board.selectPiece("b3")).move(new Position(1, 3)));
        assertFalse(Objects.requireNonNull(Board.selectPiece("b4")).move(new Position(2, 4)));
        System.out.println(Board.piecePositionHashMap.size());
        Board.displayPieces();
    }
}

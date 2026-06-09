package za.co.wethinkcode.board;

import za.co.wethinkcode.piece.*;

import java.util.LinkedHashMap;

public class Board {
    private static Position TOPLEFT = new Position(7,0);
    private static Position BOTTOMRIGHT = new Position(0,7);
    private static String piece_position = "rnbqkbnr/pppppppp/eeeeeeee/eeeeeeee/eeeeeeee/eeeeeeee/PPPPPPPP/RNBQKBNR";
    public static LinkedHashMap<Position,Piece> piecePositionHashMap = new LinkedHashMap<>();

    public Board() {
        populateReadFenString();
    }


    public void addPieceToBoard(Piece piece, Position position) {
        piecePositionHashMap.put(position,piece);
    }

    public static void populateReadFenString(){
        int x = 0;
        int y = 0;
        Piece_Colour colour;
        for (char piece : piece_position.toCharArray()) {
            Piece currentPiece = null;



            if (Character.isLowerCase(piece)) {
                colour = Piece_Colour.WHITE;
            } else {
                colour = Piece_Colour.BLACK;
            }

            if (piece == '/') {
                y += 1;
                x = 0;
                continue;
            }

            char lowered = Character.toLowerCase(piece);
            currentPiece = switch (lowered) {
                case 'r' -> new Rook(colour, new Position(x, y));
                case 'n' -> new Knight(colour, new Position(x, y));
                case 'b' -> new Bishop(colour, new Position(x, y));
                case 'q' -> new Queen(colour, new Position(x, y));
                case 'k' -> new King(colour, new Position(x, y));
                case 'p' -> new Pawn(colour, new Position(x, y));
                case 'e' -> new Empty(new Position(x, y));
                default -> currentPiece;
            };
            piecePositionHashMap.put(new Position(x,y),currentPiece);
            x += 1;
        }
    }


    // fen -> linked hash(Piece,position)
    public static void updatePiece_position(String fen_string) {
        piece_position = fen_string;
        piecePositionHashMap.clear();
        populateReadFenString();
    }

    public static void displayPieces() {
        for (var piece : piecePositionHashMap.entrySet()) {
                System.out.println(piece.getValue().getType() + " " + piece.getKey().display_position());
        }
    }

    public static Piece selectPiece(String piece_location) {
        int x;
        int y;

        char[] piece_format = piece_location.toCharArray();

        y = Character.getNumericValue(piece_format[1]) - 1;

        char letter = piece_format[0];

        x = switch (letter) {
            case 'a' -> 0;
            case 'b' -> 1;
            case 'c' -> 2;
            case 'd' -> 3;
            case 'e' -> 4;
            case 'f' -> 5;
            case 'g' -> 6;
            case 'h' -> 7;
            default -> throw new IllegalStateException("Unexpected value: " + piece_format[0]);
        };

        for (var pieces : Board.piecePositionHashMap.entrySet()) {
            if (pieces.getKey().getHorizontal() == x && pieces.getKey().getVertical() == y) {
                return pieces.getValue();
            }
        }

        return null;
    }



    // getter and setters for instance variables
    public static Position getBOTTOMRIGHT() {
        return BOTTOMRIGHT;
    }

    public static void addPiece(Piece piece,Position pos) {
        piecePositionHashMap.put(pos,piece);
    }


    public static void setBOTTOMRIGHT(Position BOTTOMRIGHT) {
        Board.BOTTOMRIGHT = BOTTOMRIGHT;
    }

    public static Position getTOPLEFT() {
        return TOPLEFT;
    }

    public static void setTOPLEFT(Position TOPLEFT) {
        Board.TOPLEFT = TOPLEFT;
    }
}

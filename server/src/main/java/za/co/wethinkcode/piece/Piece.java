package za.co.wethinkcode.piece;

import za.co.wethinkcode.board.Board;
import za.co.wethinkcode.board.Position;

import java.security.Key;

public abstract class Piece {

    private Piece_Type type;
    private int score;
    private Piece_Colour colour;
    private Position position;


    public Piece(Piece_Type type, int score, Piece_Colour colour, Position position) {
        this.type = type;
        this.position = position;
        this.colour = colour;
        this.score = score;
    }

    public abstract boolean move(Position pos);

    boolean validatePawnMove(Position target) {
        if (position.getVertical() == 1 || position.getVertical() == 6 )
        {
            for (var pieces : Board.piecePositionHashMap.entrySet()) {
                if (pieces.getValue().type == Piece_Type.EMPTY &&
                   ( pieces.getKey().getVertical() <= 3 && pieces.getKey().getVertical() > 1) && pieces.getKey().getHorizontal() == this.getPosition().getHorizontal())
                {
                    if (pieces.getKey().getHorizontal() == target.getHorizontal() && pieces.getKey().getVertical() == target.getVertical()) {
                        return true;
                    }
                }
            }
        } else if (position.getVertical() > 1) {
            for (var pieces : Board.piecePositionHashMap.entrySet()) {

                if (pieces.getValue().type == Piece_Type.EMPTY &&
                    (pieces.getKey().getVertical() == this.getPosition().getVertical() + 1 &&
                    this.getPosition().getHorizontal() == pieces.getKey().getHorizontal()
                    ))
                {
                    if (pieces.getKey().getHorizontal() == target.getHorizontal() && pieces.getKey().getVertical() == target.getVertical()) {
                        return true;
                    }
                } else if (
                        (pieces.getValue().type != Piece_Type.EMPTY &&
                        (pieces.getKey().getVertical() == this.getPosition().getVertical() + 1 &&
                        (this.getPosition().getHorizontal() == pieces.getKey().getHorizontal() + 1 || this.getPosition().getHorizontal() == pieces.getKey().getHorizontal() - 1)
                        )))
                {
                    if (pieces.getKey().getHorizontal() == target.getHorizontal() && pieces.getKey().getVertical() == target.getVertical()) {
                        return true;
                    }
                }
            }
        }




        return false;
    }


    public boolean validateRookMove(Position target) {
        Position currentBishop = this.position;
        boolean LEFT = currentBishop.getVertical() == target.getVertical() && target.getHorizontal() < currentBishop.getHorizontal();
        boolean RIGHT = currentBishop.getVertical() == target.getVertical() && target.getHorizontal() > currentBishop.getHorizontal();
        boolean UP = currentBishop.getVertical() < target.getVertical() && target.getHorizontal() == currentBishop.getHorizontal();
        boolean DOWN = currentBishop.getVertical() > target.getVertical() && target.getHorizontal() == currentBishop.getHorizontal();


        if (RIGHT || LEFT || UP || DOWN) {
            for (var KeyValuePair : Board.piecePositionHashMap.entrySet()) {

                if (KeyValuePair.getKey().getHorizontal() == currentBishop.getHorizontal() && KeyValuePair.getKey().getVertical() == currentBishop.getVertical()) {
                    continue;
                }

                if (RIGHT) {
                    if (KeyValuePair.getKey().getVertical() == target.getVertical() && KeyValuePair.getKey().getHorizontal() < target.getHorizontal() && KeyValuePair.getValue().type != Piece_Type.EMPTY) {
                        return false;
                    }

                } else if (LEFT) {
                    if (KeyValuePair.getKey().getVertical() == target.getVertical() && KeyValuePair.getKey().getHorizontal() > target.getHorizontal() && KeyValuePair.getValue().type != Piece_Type.EMPTY) {
                        return false;
                    }
                } else if (UP) {
                    if (KeyValuePair.getKey().getVertical() < target.getVertical() && KeyValuePair.getKey().getHorizontal() == target.getHorizontal() && KeyValuePair.getValue().type != Piece_Type.EMPTY) {
                        return false;
                    }
                } else {
                    if (KeyValuePair.getKey().getVertical() > target.getVertical() && KeyValuePair.getKey().getHorizontal() == target.getHorizontal() && KeyValuePair.getValue().type != Piece_Type.EMPTY) {
                        return false;
                    }
                }

                if (KeyValuePair.getKey().getHorizontal() == target.getHorizontal() && KeyValuePair.getKey().getVertical() == target.getVertical() && KeyValuePair.getValue().colour != this.colour) {
                    return true;
                }
            }
        }

        return false;
    }


    public boolean validateKingMove(Position pos) {

        Position targetPosition = checkKingSpaces(pos);


        for (var KeyValuePair : Board.piecePositionHashMap.entrySet()) {

            assert targetPosition != null;
            return pos.getVertical() == targetPosition.getVertical() && pos.getHorizontal() == targetPosition.getHorizontal() && KeyValuePair.getKey().getHorizontal() == targetPosition.getHorizontal() && KeyValuePair.getKey().getVertical() == targetPosition.getHorizontal()
                    && KeyValuePair.getValue().type != Piece_Type.KING && KeyValuePair.getValue().colour != this.colour;

        };
        return false;
    }

    public void capturePosition(Position pos) {
        Piece empty_piece = new Empty(getPosition());
        Piece currentPiece = generatePiece(pos);

        for (var piece : Board.piecePositionHashMap.entrySet()) {
            if (piece.getKey().getVertical() == pos.getVertical() && piece.getKey().getHorizontal() == pos.getHorizontal()) {
                Board.piecePositionHashMap.put(piece.getKey(),currentPiece);
                break;
            }
        }
        Board.piecePositionHashMap.put(getPosition(),empty_piece);
    }



    private Piece generatePiece(Position pos) {

        return switch (this.type) {
            case PAWN ->  new Pawn(this.colour,pos);
            case QUEEN -> new Queen(this.colour,pos);
            case ROOK -> new Rook(this.colour,pos);
            case BISHOP -> new Bishop(this.colour,pos);
            case KNIGHT -> new Knight(this.colour,pos);
            case KING -> new King(this.colour,pos);
            case EMPTY -> throw new IllegalArgumentException("cannot generate a empty block");
        };
    }


    public boolean validateBishop(Position pos) {
        Position currentPosition = this.position;

        boolean TOPRIGHT = (currentPosition.getHorizontal() < pos.getHorizontal() && currentPosition.getVertical() < pos.getVertical());
        boolean TOPLEFT = (currentPosition.getHorizontal() < pos.getHorizontal() && currentPosition.getVertical() > pos.getVertical());
        boolean BOTTOMLEFT = (currentPosition.getHorizontal() > pos.getHorizontal() && currentPosition.getVertical() > pos.getVertical());
        boolean BOTTOMRIGHT = (currentPosition.getHorizontal() > pos.getHorizontal() && currentPosition.getVertical() > pos.getVertical());

        for (int i = 0; i < 8 ; i++) {
            if (TOPRIGHT) {
                currentPosition.incrementHorizontal();
                currentPosition.incrementVertical();

                for (var KeyValuePair : Board.piecePositionHashMap.entrySet()) {
                    if (currentPosition.getVertical() == pos.getVertical() && currentPosition.getHorizontal() == pos.getHorizontal() && KeyValuePair.getKey().getVertical() == currentPosition.getVertical() && KeyValuePair.getKey().getHorizontal() == currentPosition.getHorizontal() && ( KeyValuePair.getValue().type == Piece_Type.EMPTY || KeyValuePair.getValue().colour != this.colour)) {
                        return true;
                    }
                }

            } else if (TOPLEFT) {
                currentPosition.incrementHorizontal();
                currentPosition.decrementVertical();

                for (var KeyValuePair : Board.piecePositionHashMap.entrySet()) {
                    if (currentPosition.getVertical() == pos.getVertical() && currentPosition.getHorizontal() == pos.getHorizontal() && KeyValuePair.getKey().getVertical() == currentPosition.getVertical() && KeyValuePair.getKey().getHorizontal() == currentPosition.getVertical() && ( KeyValuePair.getValue().type == Piece_Type.EMPTY || KeyValuePair.getValue().colour != this.colour)) {
                        return true;
                    }
                }

            } else if (BOTTOMLEFT) {
                currentPosition.decrementHorizontal();
                currentPosition.decrementVertical();

                for (var KeyValuePair : Board.piecePositionHashMap.entrySet()) {
                    if (currentPosition.getVertical() == pos.getVertical() && currentPosition.getHorizontal() == pos.getHorizontal() && KeyValuePair.getKey().getVertical() == currentPosition.getVertical() && KeyValuePair.getKey().getHorizontal() == currentPosition.getVertical() && ( KeyValuePair.getValue().type == Piece_Type.EMPTY || KeyValuePair.getValue().colour != this.colour)) {
                        return true;
                    }
                }

            } else if (BOTTOMRIGHT) {
                currentPosition.decrementHorizontal();
                currentPosition.incrementVertical();
                for (var KeyValuePair : Board.piecePositionHashMap.entrySet()) {
                    if (currentPosition.getVertical() == pos.getVertical() && currentPosition.getHorizontal() == pos.getHorizontal() && KeyValuePair.getKey().getVertical() == currentPosition.getVertical() && KeyValuePair.getKey().getHorizontal() == currentPosition.getVertical() && ( KeyValuePair.getValue().type == Piece_Type.EMPTY || KeyValuePair.getValue().colour != this.colour)) {
                        return true;
                    }
                }
            }

        }
        return false;
    }


    private Position checkKingSpaces(Position target) {
        Position UP = new Position(this.position.getHorizontal(), this.position.getVertical() + 1);
        Position DOWN = new Position(this.position.getHorizontal(), this.position.getVertical() - 1);
        Position LEFT = new Position(this.position.getHorizontal() - 1, this.position.getVertical());
        Position RIGHT = new Position(this.position.getHorizontal() + 1, this.position.getVertical());
        Position TOPLEFT = new Position(this.position.getHorizontal() - 1, this.position.getVertical() + 1);
        Position BOTTOMLEFT = new Position(this.position.getHorizontal() - 1, this.position.getVertical() - 1);
        Position TOPRIGHT = new Position(this.position.getHorizontal() + 1, this.position.getVertical() + 1);
        Position BOTTOMRIGHT = new Position(this.position.getHorizontal() + 1, this.position.getVertical() - 1);

        if (target.getVertical() == UP.getVertical() && target.getHorizontal() == UP.getHorizontal()) {
            return UP;
        } else if (target.getVertical() == DOWN.getVertical() && target.getHorizontal() == DOWN.getHorizontal()) {
            return DOWN;
        } else if (target.getVertical() == LEFT.getVertical() && target.getHorizontal() == LEFT.getHorizontal()) {
            return LEFT;
        } else if (target.getVertical() == RIGHT.getVertical() && target.getHorizontal() == RIGHT.getHorizontal()) {
            return RIGHT;
        } else if (target.getVertical() == TOPLEFT.getVertical() && target.getHorizontal() == TOPLEFT.getHorizontal()) {
            return TOPLEFT;
        } else if (target.getVertical() == TOPRIGHT.getVertical() && target.getHorizontal() == TOPRIGHT.getHorizontal()) {
            return TOPRIGHT;
        } else if (target.getVertical() == BOTTOMRIGHT.getVertical() && target.getHorizontal() == BOTTOMRIGHT.getHorizontal()) {
            return BOTTOMRIGHT;
        } else if (target.getVertical() == BOTTOMLEFT.getVertical() && target.getHorizontal() == BOTTOMLEFT.getHorizontal()) {
            return BOTTOMLEFT;
        };

        return null;
    }


    // Below is getters and setters
    public Piece_Colour getColour() {
        return colour;
    }

    public int getScore() {
        return score;
    }

    public Position getPosition() {

        for (var piece : Board.piecePositionHashMap.entrySet()) {
            if (piece.getKey().getHorizontal() == this.position.getHorizontal() && piece.getKey().getVertical() == this.position.getVertical()) {
                return piece.getKey();
            }
        }
        return null;
    }

    public Piece_Type getType() {
        return type;
    }

    public void setColour(Piece_Colour colour) {
        this.colour = colour;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setType(Piece_Type type) {
        this.type = type;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}

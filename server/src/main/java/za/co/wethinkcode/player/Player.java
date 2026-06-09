package za.co.wethinkcode.player;

import za.co.wethinkcode.piece.Piece_Colour;

public abstract class Player {
    private Piece_Colour colour ;
    private int points_obtained;
    private boolean TurnToPlay;


    public Player(Piece_Colour colour) {
        this.colour = colour;
        this.TurnToPlay = determinePlayerTurn(this.colour);
    }


    private boolean determinePlayerTurn(Piece_Colour playerColour) {
        if (playerColour == Piece_Colour.WHITE) {
            return true;
        } else {
            return false;
        }
    }

    // Getters for the player class
    public Piece_Colour getColour() {
        return this.colour;
    }


}

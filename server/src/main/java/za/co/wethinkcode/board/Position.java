package za.co.wethinkcode.board;

public class Position {
    private int horizontal;
    private int vertical;

    public Position(int horizontal, int vertical) {
        this.horizontal = positiveNum(horizontal);
        this.vertical = positiveNum(vertical);
    }


    // returns a non-negative int args(int)
    public int positiveNum(int num) throws IllegalArgumentException {

        if (num < -100) {
            throw new IllegalArgumentException("Cannot be a negative number.");
        } else if (num > 800) {
            throw new IllegalArgumentException("Cannot be bigger than 8.");

        }
        return num;
    }

    public int getHorizontal() {
        return horizontal;
    }

    public int getVertical() {
        return vertical;
    }

    public void incrementHorizontal() {
        this.horizontal++;
    }

    public void incrementVertical() {
        this.vertical++;
    }

    public void decrementVertical() {
        this.vertical--;
    }

    public void decrementHorizontal() {
        this.horizontal--;
    }

    public String display_position() {
        return String.format("(hoz:%d,vert:%d)",this.horizontal,this.vertical);
    }
}

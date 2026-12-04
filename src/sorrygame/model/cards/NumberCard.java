package sorrygame.model.cards;

public abstract class NumberCard extends Card{
    //attributes
    private int number;

    //constructor
    public NumberCard(int number, String description) {
        super(description);
        this.number = number;
    }

    public int getNumber() {
        return number;
    }
}

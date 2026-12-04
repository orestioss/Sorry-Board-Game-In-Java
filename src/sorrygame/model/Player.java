package sorrygame.model;

public class Player {
    //attributes
    private String name;
    private GameColor color;
    private Pawn[] pawns;

    //constructor
    public Player(String name, GameColor color) {
        this.name = name;
        this.color = color;
        this.pawns = new Pawn[]{new Pawn(this), new Pawn(this)};
    }

    //methods
    public String getName() {return name;}
    public GameColor getColor() {return color;}
    public Pawn[] getPawns() {return pawns;}
    public Pawn getPawn(int index) {return pawns[index];}
    public boolean hasWon() {return false;}
    public boolean hasPawnAtStart() {return false;}
    public boolean hasPawnOnMainTrack() {return false;}
}

package sorrygame.model;

/**
 * A Sorry! player with a name, color, and two pawns.
 * <p>The player always has exactly two pawns, and both pawns have this player as their owner.
 * In this game, player colors are RED and YELLOW.</p>
 */
public class Player {
    /** Name shown in the game. */
    private String name;
    /** Player color. */
    private GameColor color;
    /** The player's two pawns. */
    private Pawn[] pawns;

    /**
     * Creates a player and its two pawns.
     * @param name player name
     * @param color player color
     * <p>Precondition: the name is not empty and the color is RED or YELLOW.</p>
     * <p>Postcondition: the player has two pawns that refer to this player as their owner.</p>
     */
    public Player(String name, GameColor color) {
        this.name = name;
        this.color = color;
        this.pawns = new Pawn[]{new Pawn(this), new Pawn(this)};
    }

    /**
     * Returns the player's name.
     * @return player name
     */
    public String getName() {return name;}
    /**
     * Returns the player's color.
     * @return player color
     */
    public GameColor getColor() {return color;}
    /**
     * Returns the player's two pawns.
     * @return array of the player's pawns
     */
    public Pawn[] getPawns() {return pawns;}

    /**
     * Returns one of the player's pawns.
     * @param index index 0 or 1
     * @return pawn at that array index
     * <p>Precondition: the index is 0 or 1.</p>
     */
    public Pawn getPawn(int index) {return pawns[index];}

    /**
     * Checks whether both pawns are at this player's Home.
     * @return {@code true} if the player has won
     */
    public boolean hasWon() {return false;}

    /**
     * Checks whether at least one pawn is at Start.
     * @return {@code true} if a pawn is at Start
     */
    public boolean hasPawnAtStart() {return false;}

    /**
     * Checks whether at least one pawn is on the main track.
     * @return {@code true} if a pawn is on the main track
     */
    public boolean hasPawnOnMainTrack() {return false;}
}

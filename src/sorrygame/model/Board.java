package sorrygame.model;

import java.util.ArrayList;
import sorrygame.model.squares.HomeSquare;
import sorrygame.model.squares.SafetyZoneSquare;
import sorrygame.model.squares.Square;
import sorrygame.model.squares.StartSlideSquare;
import sorrygame.model.squares.StartSquare;

/**
 * Stores the Sorry! board and helps check and make moves.
 * <p>After initialization, it has a main track, a Start and Home for each player, five Safety Zone
 * squares per player, and eight slides.</p>
 */
public class Board {
    /** Arrangement of squares as they appear on the 16x16 board. */
    private Square[][] grid;
    /** Squares on the main track, in movement order. */
    private ArrayList<Square> mainTrack;
    /** Start square for each player. */
    private StartSquare[] startSquares;
    /** Home square for each player. */
    private HomeSquare[] homeSquares;
    /** Five Safety Zone squares for each player. */
    private SafetyZoneSquare[][] safetyZones;
    /** Starting square of each slide. */
    private StartSlideSquare[] slideStarts;

    /** Creates an empty board, which is filled by {@link #initializeBoard(Player[])}. */
    public Board() {
        this.mainTrack = new ArrayList<>();
    }

    /**
     * Sets up the grid, track, and all special squares.
     * @param players the two players in the game
     * <p>Precondition: there are two players, one {@code RED} and one {@code YELLOW}.</p>
     * <p>Postcondition: the 16x16 board, Start, Home, Safety Zone, and eight slides are ready.</p>
     */
    public void initializeBoard(Player[] players) {}

    /**
     * Returns a square from the grid.
     * @param row row from 0 to 15
     * @param column column from 0 to 15
     * @return the square at that position
     * <p>Precondition: the board is initialized and both indexes are valid.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    public Square getSquare(int row, int column) {return null;}

    /**
     * Returns a square from the main track.
     * @param position index in the track list, starting from 0
     * @return the square at this index
     * <p>Precondition: the board is initialized and the index is within the track.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    public Square getTrackSquare(int position) {return null;}

    /**
     * Finds the player's Start square.
     * @param player a player in the game
     * @return the player's Start square
     * <p>Precondition: the player is one of the two players in the game.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    public StartSquare getStartSquare(Player player) {return null;}

    /**
     * Finds the player's Home square.
     * @param player a player in the game
     * @return the player's Home square
     * <p>Precondition: the player is one of the two players in the game.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    public HomeSquare getHomeSquare(Player player) {return null;}

    /**
     * Returns a square from the player's Safety Zone.
     * @param player player who owns the zone
     * @param position index in the zone, from 0 to 4
     * @return the Safety Zone square
     * <p>Precondition: the player is in the game and the index is from 0 to 4.</p>
     */
    public SafetyZoneSquare getSafetyZoneSquare(Player player, int position) {return null;}

    /**
     * Finds where a pawn would land without moving it.
     * @param pawn pawn to move
     * @param steps number of steps
     * @param movingForward {@code true} to move forward, {@code false} to move backward
     * @return destination square, or {@code null} if there is no legal destination
     * <p>Precondition: the board is initialized, the pawn is on the board, and steps are positive.</p>
     * <p>Postcondition: the pawn's position is unchanged.</p>
     */
    public Square getDestination(Pawn pawn, int steps, boolean movingForward) {return null;}

    /**
     * Checks whether a move is legal under the board rules.
     * @param pawn pawn to move
     * @param steps number of steps
     * @param movingForward direction of the move
     * @return {@code true} if the move is allowed
     * <p>Precondition: the board is initialized and steps are positive.</p>
     * <p>Postcondition: no positions change.</p>
     */
    public boolean canMove(Pawn pawn, int steps, boolean movingForward) {return false;}

    /**
     * Checks whether a pawn can leave Start and enter the main track.
     * @param pawn pawn on its own Start square
     * @return {@code true} if the entry square is available
     * <p>Precondition: the pawn is on its owner's Start.</p>
     * <p>Postcondition: the board is unchanged.</p>
     */
    public boolean canStartPawn(Pawn pawn) {return false;}

    /**
     * Moves a pawn to a destination that has already been checked.
     * @param pawn pawn to move
     * @param destination destination square
     * <p>Precondition: the move is legal and the square does not contain one of the player's own pawns.</p>
     * <p>Postcondition: the old square is empty and the new square contains the pawn. If an opponent's pawn was there,
     * it returns to Start. Any slide is handled separately.</p>
     */
    public void movePawn(Pawn pawn, Square destination) {}

    /**
     * Sends a pawn back to its owner's Start.
     * @param pawn pawn to return
     * <p>Precondition: the pawn has an owner and the board is initialized.</p>
     * <p>Postcondition: the old square is empty and the pawn is at Start.</p>
     */
    public void sendPawnToStart(Pawn pawn) {}

    /**
     * Swaps the positions of one of the current player's pawns and an opponent's pawn.
     * @param ownPawn pawn owned by the current player
     * @param oppPawn pawn owned by the opponent
     * <p>Precondition: both pawns are in positions where swapping is allowed.</p>
     * <p>Postcondition: the pawns take each other's positions. A foreign slide is activated if a pawn lands on its start.</p>
     */
    public void swapPawns(Pawn ownPawn, Pawn oppPawn) {}

    /**
     * Activates a foreign slide that a pawn has reached.
     * @param slideStart first square of the slide
     * <p>Precondition: a pawn is on the first square and the slide has a different color from the pawn.</p>
     * <p>Postcondition: the moving pawn goes to the end and all other pawns on the slide return to their Starts.</p>
     */
    public void activateSlide(StartSlideSquare slideStart) {}

    /**
     * Returns the path followed by the pawns.
     * @return squares on the main track, in order
     * <p>Postcondition: the board is unchanged.</p>
     */
    public ArrayList<Square> getMainTrack() {return mainTrack;}
}

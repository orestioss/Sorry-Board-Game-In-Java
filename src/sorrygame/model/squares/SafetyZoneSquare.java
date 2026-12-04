package sorrygame.model.squares;

import sorrygame.model.GameColor;

public class SafetyZoneSquare extends Square {
    //attributes
    private int zonePosition;

    //constructor
    public SafetyZoneSquare(int position, int zonePosition, GameColor ownerColor) {
        super(position, ownerColor, ownerColor);
        this.zonePosition = zonePosition;
    }

    //methods
    public int getZonePosition() {return zonePosition;}
}

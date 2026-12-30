package eu.matfx.strategy_command.terrain;

import java.util.EnumSet;

/**
 * Dient lediglich für die räumliche Einteilung eines Hexfeldes
 */
public enum HexSector
{
    CENTER,
    NORTH,
    NORTH_EAST,
    SOUTH_EAST,
    SOUTH,
    SOUTH_WEST,
    NORTH_WEST,
    
    ;
   
    /**
     * Liefert alle unmittelbar angrenzenden Sektoren
     * innerhalb desselben Hexfeldes.
     *
     * Benachbarte Hexfelder werden nicht berücksichtigt.
     *
     * @return Angrenzende Sektoren
     */
    public EnumSet<HexSector> getNeighbors()
    {
        return switch (this)
        {
            case CENTER -> EnumSet.of(
                    NORTH, NORTH_EAST, SOUTH_EAST,
                    SOUTH, SOUTH_WEST, NORTH_WEST);

            case NORTH -> EnumSet.of(
                    NORTH_WEST, CENTER, NORTH_EAST);

            case NORTH_EAST -> EnumSet.of(
                    NORTH, CENTER, SOUTH_EAST);

            case SOUTH_EAST -> EnumSet.of(
                    NORTH_EAST, CENTER, SOUTH);

            case SOUTH -> EnumSet.of(
                    SOUTH_EAST, CENTER, SOUTH_WEST);

            case SOUTH_WEST -> EnumSet.of(
                    SOUTH, CENTER, NORTH_WEST);

            case NORTH_WEST -> EnumSet.of(
                    SOUTH_WEST, CENTER, NORTH);
        };
    }
    
    /**
     * Liefert den gegenüberliegenden Sektor des
     * angrenzenden Hexfeldes.
     *
     * Das Zentrum besitzt keinen Außennachbarn.
     *
     * @return Gegenüberliegender Sektor
     */
    public HexSector getOpposite()
    {
        return switch (this)
        {
            case NORTH      -> SOUTH;
            case NORTH_EAST -> SOUTH_WEST;
            case SOUTH_EAST -> NORTH_WEST;
            case SOUTH      -> NORTH;
            case SOUTH_WEST -> NORTH_EAST;
            case NORTH_WEST -> SOUTH_EAST;

            case CENTER -> throw new IllegalStateException(
                    "CENTER has no external neighbor");
        };
    }
}
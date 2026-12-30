package eu.matfx.strategy_command.terrain;

import java.util.HashMap;
import java.util.Map;

/**
 * Verwaltet alle Hexfelder die das Spiel benötigt bzw. später darstellen soll.
 */
public class HexMap {
	
	private final Map<HexCoordinate, Hexfield> hexFields = new HashMap<>();
	
	public void addHexfield(Hexfield hexfield)
	{
		 HexCoordinate coordinate = hexfield.getHexCoordinate();
		 if (hexFields.putIfAbsent(coordinate, hexfield) != null)
	     {
	            throw new IllegalArgumentException(
	                "Hexfield already exists at " + coordinate);
	     }
	}
	
	public Hexfield getHexfield(HexCoordinate hexCoordinate)
	{
		return hexFields.get(hexCoordinate);
	}

	public Hexfield getNeighbor(HexCoordinate hexCoordinate, HexSector hexSector)
	{
        HexCoordinate toFieldCoords = hexCoordinate.getNeighbor(hexSector);

        return getHexfield(toFieldCoords);
    }

}

package eu.matfx.strategy_command.terrain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import eu.matfx.strategy_command.terrain.river.River;

/**
 * Verwaltet alle Hexfelder die das Spiel benötigt bzw. später darstellen soll.
 */
public class HexMap {
	
	private final Map<HexCoordinate, Hexfield> hexFields = new HashMap<>();
	
	private final List<River> rivers = new ArrayList<>();
	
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

	public List<River> getRivers() {
		return Collections.unmodifiableList(rivers);
	}
	
	public void addRiver(River river)
	{
		this.rivers.add(river);
	}

}

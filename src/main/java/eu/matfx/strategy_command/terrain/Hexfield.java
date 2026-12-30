package eu.matfx.strategy_command.terrain;

import java.util.EnumMap;
import java.util.Map;

/**
 * Logische Aufteilung eines Hexfeldes in sieben Sektoren.
 *
 *                  ________________
 *                 / \            / \
 *                /   \    N     /   \
 *               /     \________/     \
 *              /      /        \      \
 *             /  NW  /          \  NE  \
 *            /      /            \      \
 *           <------<    CENTER    >------>
 *            \      \            /      /
 *             \  SW  \          /  SE  /
 *              \      \________/      /
 *               \     /        \     /
 *                \   /    S     \   /
 *                 \_/____________\_/
 *
 * Sektoren im Uhrzeigersinn:
 *
 * 0 = CENTER      Zentrum
 * 1 = NORTH       Norden
 * 2 = NORTH_EAST  Nordosten
 * 3 = SOUTH_EAST  Südosten
 * 4 = SOUTH       Süden
 * 5 = SOUTH_WEST  Südwesten
 * 6 = NORTH_WEST  Nordwesten
 *
 * Das zentrale Hexagon besitzt die halbe Kantenlänge
 * des äußeren Hexagons.
 *
 * Flächenverteilung:
 * - Zentrum             25,0 %
 * - Je Außensektor      12,5 %
 *
 * Das Zentrum dient als regulärer Zielpunkt bei einer
 * Marschbewegung von einem Hexfeld zum nächsten.
 */
public class Hexfield {
	
	public final Map<HexSector, HexSegment> segmentMap;
	
	public final HexCoordinate hexCoordinate;
	
	public Hexfield(Map<HexSector, HexSegment> segmentMap, HexCoordinate hexCoordinate)
	{
		this.segmentMap = new EnumMap<>(HexSector.class);
		//Stellt sicher dass alle Felder auch belegt sind
        for (HexSector sector : HexSector.values())
        {
            HexSegment segment = segmentMap.get(sector);

            if (segment == null || segment.getHexSector() != sector)
            {
                throw new IllegalArgumentException(
                    "Invalid or missing segment: " + sector);
            }

            this.segmentMap.put(sector, segment);
        }
        
        this.hexCoordinate = hexCoordinate;
	}

	public Map<HexSector, HexSegment> getSegmentMap() {
		return segmentMap;
	}

	public HexCoordinate getHexCoordinate() {
		return hexCoordinate;
	}
	
	

}

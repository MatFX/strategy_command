package eu.matfx.strategy_command;

import static org.junit.jupiter.api.Assertions.*;

import java.util.EnumMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import eu.matfx.strategy_command.terrain.HexCoordinate;
import eu.matfx.strategy_command.terrain.HexMap;
import eu.matfx.strategy_command.terrain.HexPosition;
import eu.matfx.strategy_command.terrain.HexSector;
import eu.matfx.strategy_command.terrain.HexSegment;
import eu.matfx.strategy_command.terrain.HexSegmentBorder;
import eu.matfx.strategy_command.terrain.Hexfield;
import eu.matfx.strategy_command.terrain.TerrainType;
import eu.matfx.strategy_command.terrain.river.River;
import eu.matfx.strategy_command.terrain.river.RiverAlongBorder;
import eu.matfx.strategy_command.terrain.river.RiverThroughSegment;

class HexMapTest 
{
	private HexMap hexMap;
	
	@BeforeEach
    public void init() {
		hexMap = new HexMap();

		
		hexMap.addHexfield(this.createHexfield(new HexCoordinate(0,0), TerrainType.HILLS, 350));
		hexMap.addHexfield(this.createHexfield(new HexCoordinate(0,-1), TerrainType.OPEN_TERRAIN, 200));
		hexMap.addHexfield(this.createHexfield(new HexCoordinate(1,-1), TerrainType.OPEN_TERRAIN, 180));
		hexMap.addHexfield(this.createHexfield(new HexCoordinate(1,0), TerrainType.HILLS, 320));
		hexMap.addHexfield(this.createHexfield(new HexCoordinate(0,1), TerrainType.MOUNTAINS, 850));
		hexMap.addHexfield(this.createHexfield(new HexCoordinate(-1,1), TerrainType.HILLS, 380));
		hexMap.addHexfield(this.createHexfield(new HexCoordinate(-1,0), TerrainType.FOREST, 250));
		
		
		// Erster Flussabschnitt zwischen Wald und Hügelland
		HexPosition forest = new HexPosition(
		        new HexCoordinate(-1, 0), HexSector.SOUTH);

		HexPosition hills = new HexPosition(
		        new HexCoordinate(-1, 1), HexSector.NORTH);

		HexSegmentBorder border = new HexSegmentBorder(forest, hills);

		RiverAlongBorder riverSection = new RiverAlongBorder(
		        15.0, 1.5, 0.8, border);
		
		River river = new River("Testfluss");
		river.addSection(riverSection);
		
		//nochals border
		forest = new HexPosition(
		        new HexCoordinate(-1, 0), HexSector.SOUTH_EAST);
		
		hills = new HexPosition(
		        new HexCoordinate(0, 0), HexSector.NORTH_WEST);
		border = new HexSegmentBorder(forest, hills);
		riverSection = new RiverAlongBorder(
		        15.0, 1.5, 0.8, border);
		river.addSection(riverSection);
		
		//jetzt ein Stück das durchgeht
		//RiverThroughSegment
		
		HexPosition center = new HexPosition(
		        new HexCoordinate(0, 0), HexSector.CENTER);

		HexSegmentBorder exitBorder = new HexSegmentBorder(hills, center);
		RiverThroughSegment throughSegment = new RiverThroughSegment(
		        15.0, 1.5, 0.8, hills, border, exitBorder);

		river.addSection(throughSegment);
		
		//Vierter Abschnitt
		
		HexSegmentBorder entryBorder = exitBorder;
		
		HexPosition southEast = new HexPosition(
		        new HexCoordinate(0, 0), HexSector.SOUTH_EAST);
		
		exitBorder = new HexSegmentBorder(center, southEast );
		throughSegment = new RiverThroughSegment(
			        15.0, 1.5, 0.8, center, entryBorder, exitBorder);
		river.addSection(throughSegment);
		 
		hexMap.addRiver(river);

    }

	@Test
	void testGetHexfield() {
		
		Hexfield hexfield = hexMap.getHexfield(new HexCoordinate(0,0));
		assertNotNull(hexfield);
		
		assertEquals(7, hexfield.getSegmentMap().size());
		
		HexSegment centerSegment = hexfield.getSegmentMap().get(HexSector.CENTER);
		assertNotNull(centerSegment);
		
		assertEquals(350, centerSegment.getElevation());
		assertEquals(TerrainType.HILLS, centerSegment.getTerrainType());
	}
	
	
	
	@ParameterizedTest(name = "{0} -> Koordinate ({1}, {2}) Gelände: {3}")
	@CsvSource({
	    "NORTH,       0, -1, OPEN_TERRAIN",
	    "NORTH_EAST,  1, -1, OPEN_TERRAIN",
	    "SOUTH_EAST,  1,  0, HILLS",
	    "SOUTH,       0,  1, MOUNTAINS",
	    "SOUTH_WEST, -1,  1, HILLS",
	    "NORTH_WEST, -1,  0, FOREST"
	})
	void testGetNeighbor(HexSector direction,
	                     int q,
	                     int r,
	                     TerrainType terrainType)
	{
	    Hexfield hexfield = hexMap.getNeighbor(
	            new HexCoordinate(0,0), direction);

	    assertNotNull(hexfield);
	    assertEquals(new HexCoordinate(q, r), hexfield.getHexCoordinate());
	    assertEquals(terrainType,
	            hexfield.getSegmentMap().get(HexSector.CENTER).getTerrainType());
	}
	

	@ParameterizedTest(name = "Koordinate ({0}, {1}) Sector: {2}")
	@CsvSource({
		"0, -1,		NORTH",
		"1, -1,     NORTH_EAST",
		"1,  0,     SOUTH_EAST",
		"0,  1,     SOUTH",
	    "-1, 1,     SOUTH_WEST",
	    "-1, 0,     NORTH_WEST",
	})
	void testMapBoundary(int q, int r, HexSector direction)
	{
		Hexfield hexfield = hexMap.getNeighbor(new HexCoordinate(q,r), direction);
		assertNull(hexfield);
	}
	
	private Hexfield createHexfield(HexCoordinate coordinate,
            TerrainType terrainType,
            int elevation)
	{
		
		Map<HexSector, HexSegment> segmentMap = new EnumMap<>(HexSector.class);
		for (HexSector sector : HexSector.values())
		{
		    segmentMap.put(sector, new HexSegment(sector, terrainType, elevation));
		}
		return new Hexfield(segmentMap, coordinate);
	}
}

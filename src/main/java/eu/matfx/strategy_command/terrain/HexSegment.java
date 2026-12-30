package eu.matfx.strategy_command.terrain;

public class HexSegment 
{
	
	private final HexSector hexSector;

	private final TerrainType terrainType;
	/**
	 * Hoehe in Meter
	 */
	private final int elevation;

	public HexSegment(HexSector hexSector, TerrainType terrainType, int elevation)
	{
		this.hexSector = hexSector;
		this.terrainType = terrainType;
		this.elevation = elevation;
	}

	public HexSector getHexSector() {
		return hexSector;
	}

	public TerrainType getTerrainType() {
		return terrainType;
	}

	public int getElevation() {
		return elevation;
	}
	
	
}

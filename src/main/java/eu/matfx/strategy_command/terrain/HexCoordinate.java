package eu.matfx.strategy_command.terrain;

public record HexCoordinate(int q, int r) 
{
	
	/**
	 * übergeben wird der Parameter für den die Koordinate ermittelt werden soll
	 * @param hexSector
	 * @return
	 */
	public HexCoordinate getNeighbor(HexSector hexSector)
	{
		switch(hexSector)
		{
			case NORTH: return new HexCoordinate(this.q, this.r-1);
			case NORTH_EAST: return new HexCoordinate(this.q+1, this.r-1);
			case SOUTH_EAST: return new HexCoordinate(this.q+1, this.r);
			case SOUTH: return new HexCoordinate(this.q, this.r+1);
			case SOUTH_WEST: return new HexCoordinate(this.q-1, this.r+1);
			case NORTH_WEST: return new HexCoordinate(this.q-1, this.r);
			
			default:
			case CENTER : throw new IllegalArgumentException(
                    "center has no external neighbors");
		}
		
		
	}
}

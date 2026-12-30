package eu.matfx.strategy_command.terrain;

/**
 * Die übergebenen Felder müssen Nachbarn zueinander seien.
 */
public class HexSegmentBorder 
{
	
	private final HexPosition positionA;
	private final HexPosition positionB;
	
	public HexSegmentBorder(HexPosition positionA, HexPosition positionB)
	{
		if (positionA == null || !positionA.isNeighbor(positionB))
	    {
	        throw new IllegalArgumentException(
	            "Positions must be adjacent");
	    }

		this.positionA = positionA;
		this.positionB = positionB;
	}

	public HexPosition getPositionA() {
		return positionA;
	}

	public HexPosition getPositionB() {
		return positionB;
	}
	
	@Override
	public boolean equals(Object obj)
	{
	    if (this == obj)
	        return true;

	    if (!(obj instanceof HexSegmentBorder other))
	        return false;
	    	
	    return (this.positionA.equals(other.positionA)
	            && this.positionB.equals(other.positionB))
	        || (this.positionA.equals(other.positionB)
	            && this.positionB.equals(other.positionA));
	}
	
	@Override
	public int hashCode()
	{
	    return positionA.hashCode() + positionB.hashCode();
	}
	
	

}

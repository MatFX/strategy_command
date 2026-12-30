package eu.matfx.strategy_command.terrain;


public record HexPosition(HexCoordinate coordinate, HexSector sector)
{
	
	/**
	 * Prüft, ob zwei Positionen unmittelbar aneinandergrenzen.
	 *
	 * @param other Zu prüfende Position
	 * @return true, wenn beide Positionen eine gemeinsame Grenze besitzen
	 */
	public boolean isNeighbor(HexPosition other)
	{
	    if (other == null)
	        return false;

	    // Beide Positionen befinden sich im selben Hexfeld
	    if (this.coordinate.equals(other.coordinate()))
	    {
	        return this.sector.getNeighbors().contains(other.sector());
	    }

	    // Das Zentrum besitzt keine Verbindung zu anderen Hexfeldern
	    if (this.sector == HexSector.CENTER || other.sector() == HexSector.CENTER)
	    {
	        return false;
	    }

	    // Koordinate des angrenzenden Hexfeldes ermitteln
	    HexCoordinate neighborCoordinate = this.coordinate.getNeighbor(this.sector);

	    // Prüfen, ob die Hexfelder aneinandergrenzen
	    if (!neighborCoordinate.equals(other.coordinate()))
	    {
	        return false;
	    }

	    // Prüfen, ob sich die beiden Sektoren gegenüberliegen
	    return this.sector.getOpposite() == other.sector();
	}
}
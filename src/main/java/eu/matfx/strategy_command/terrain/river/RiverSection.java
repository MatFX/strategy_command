package eu.matfx.strategy_command.terrain.river;

public abstract class RiverSection 
{
	private final RiverSectionType riverSectionType;
	
	/**
	 * Breite in Metern
	 */
	private double width;
	/**
	 * Tiefe in Metern
	 */
	private double depth;
	/**
	 * Fließgeschwindigkeit in Meter pro Sekunde
	 */
	private double flowVelocity;
	
	protected RiverSection(RiverSectionType riverSectionType, double width, double depth, double flowVelocity)
	{
		this.riverSectionType = riverSectionType;
		this.width = width;
		this.depth = depth;
		this.flowVelocity = flowVelocity;
	}

	
	public RiverSectionType getRiverSectionType() {
		return riverSectionType;
	}


	public double getWidth() {
		return width;
	}


	public double getDepth() {
		return depth;
	}


	public double getFlowVelocity() {
		return flowVelocity;
	}


	public void setWidth(double width) {
		this.width = width;
	}


	public void setDepth(double depth) {
		this.depth = depth;
	}


	public void setFlowVelocity(double flowVelocity) {
		this.flowVelocity = flowVelocity;
	}

}

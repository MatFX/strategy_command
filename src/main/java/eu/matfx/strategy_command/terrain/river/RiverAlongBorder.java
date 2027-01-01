package eu.matfx.strategy_command.terrain.river;

import eu.matfx.strategy_command.terrain.HexSegmentBorder;

public class RiverAlongBorder extends RiverSection{
	
	private final HexSegmentBorder hexSegmentBorder;

	public RiverAlongBorder(double width, double depth, double flowVelocity,
			HexSegmentBorder hexSegmentBorder) {
		super(RiverSectionType.ALONG_BORDER, width, depth, flowVelocity);
		this.hexSegmentBorder = hexSegmentBorder;
	}

	public HexSegmentBorder getHexSegmentBorder() {
		return hexSegmentBorder;
	}

	

	
}

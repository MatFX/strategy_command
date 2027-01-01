package eu.matfx.strategy_command.terrain.river;

import eu.matfx.strategy_command.terrain.HexPosition;
import eu.matfx.strategy_command.terrain.HexSegmentBorder;

public class RiverThroughSegment extends RiverSection{

	private final HexPosition position;
	private final HexSegmentBorder entryBorder;
	private final HexSegmentBorder exitBorder;
	
	public RiverThroughSegment(double width, double depth, double flowVelocity,
			HexPosition position, HexSegmentBorder entryBorder, HexSegmentBorder exitBorder) {
		super(RiverSectionType.THROUGH_SEGMENT, width, depth, flowVelocity);
		this.position = position;
		this.entryBorder = entryBorder;
		this.exitBorder = exitBorder;
	}

	public HexPosition getPosition() {
		return position;
	}

	public HexSegmentBorder getEntryBorder() {
		return entryBorder;
	}

	public HexSegmentBorder getExitBorder() {
		return exitBorder;
	}
	
	

}

package eu.matfx.strategy_command.terrain.routes.street;

import eu.matfx.strategy_command.terrain.routes.RouteType;

public enum RoadType implements RouteType {

	/**
	 * Autobahn
	 */
	HIGHWAY,
	
	/**
	 * Hauptstraße
	 */
	MAIN_ROAD,
	
	/**
	 * Nebenstraße
	 */
	SECONDARY_ROAD,
	
	/**
	 * Befestigter Weg, beispielsweise ein Forst- oder Wirtschaftsweg
	 */
	PAVED_TRACK,
	
	/**
	 * Unbefestigter Weg
	 */
	UNPAVED_TRACK
	
}

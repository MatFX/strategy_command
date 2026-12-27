package eu.matfx.strategy_command.weather;

/**
 * Der klimatische Typ hat Auswirkungen auf die Ermittlung des Wetters.
 * <br>Jede Region (Hex-Feld) ist einem Typ zugewiesen, der sich auch während des Spiels nicht ändert
 */
public enum ClimateRegionType 
{
	/**
	 * Milde Winter, kühlere Sommer und häufige Niederschläge
	 */
	OCEANIC,
	
	/**
	 * Bsp. Wechsel zwischen ozeanischen und kontinentalen Einflüssen
	 */
	TRANSITIONAL,
	
	/**
	 * Kalte Winter, warme Sommer, 
	 */
	CONTINENTAL,
	
	/**
	 * Höhenabhängige Temperaturen, längere Schneeperioden
	 */
	ALPINE,

	
	;

}

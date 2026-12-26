package eu.matfx.strategy_command.weather;

public enum WeatherType
{
	/**
	 * Klarer oder nahezu wolkenloser Himmel.
	 */
	CLEAR,
	/**
	 * Bewölkter Himmel ohne Niederschlag.
	 */
	CLOUDY,
	/**
	 * Leichter bis mäßiger Regen.
	 */
	RAIN,
	/**
	 * Starkregen mit anhaltendem, intensivem Niederschlag.
	 */
	HEAVY_RAIN,
	/**
	 * Nebel mit eingeschränkter Sichtweite.
	 */
	FOG,
	/**
	 * Leichter bis mäßiger Schneefall.
	 */
	SNOW,
	/**
	 * Starker Schneefall.
	 */
	HEAVY_SNOW,
	/**
	 * Gewitter mit Blitz, Donner und möglichen Niederschlägen.
	 */
	THUNDERSTORM,
	/**
	 * Sturm mit hohen Windgeschwindigkeiten.
	 */
	STORM,
	/**
	 * Eisregen mit möglicher Glatteisbildung.
	 */
	FREEZING_RAIN;
}

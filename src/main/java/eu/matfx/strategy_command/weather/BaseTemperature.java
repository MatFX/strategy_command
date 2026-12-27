package eu.matfx.strategy_command.weather;

import java.time.Month;
import java.util.EnumMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Matrix für die Basistemperature je nach Hemisphäre
 */
public class BaseTemperature 
{
	
	private static final BaseTemperature instance = new BaseTemperature();
	
	
	private final Map<Month, Map<ClimateRegionType, Double>> northernTemperature = new EnumMap<>(Month.class);
	
	private BaseTemperature()
	{
		initNorthernTemperature();
	}
	
	private void initNorthernTemperature()
	{
	    //       Month          OCEANIC  TRANSITIONAL  CONTINENTAL  ALPINE
	    addMonth(Month.JANUARY,         5d,     0d,    -6d,    -8d);
	    addMonth(Month.FEBRUARY,        5d,     2d,    -4d,    -7d);
	    addMonth(Month.MARCH,           7d,     6d,     1d,    -4d);
	    addMonth(Month.APRIL,          10d,    10d,     8d,     0d);
	    addMonth(Month.MAY,            13d,    14d,    15d,     5d);
	    addMonth(Month.JUNE,           16d,    18d,    19d,     9d);
	    addMonth(Month.JULY,           18d,    20d,    22d,    12d);
	    addMonth(Month.AUGUST,         18d,    19d,    21d,    11d);
	    addMonth(Month.SEPTEMBER,      16d,    15d,    15d,     7d);
	    addMonth(Month.OCTOBER,        12d,    10d,     8d,     3d);
	    addMonth(Month.NOVEMBER,        8d,     5d,     2d,    -2d);
	    addMonth(Month.DECEMBER,        6d,     2d,    -3d,    -6d);
	}
	
	private void addMonth(Month month, double oceanic, double transitional,
	        double continental, double alpine)
	{
	    Map<ClimateRegionType, Double> temperatures =
	            new EnumMap<>(ClimateRegionType.class);

	    temperatures.put(ClimateRegionType.OCEANIC, oceanic);
	    temperatures.put(ClimateRegionType.TRANSITIONAL, transitional);
	    temperatures.put(ClimateRegionType.CONTINENTAL, continental);
	    temperatures.put(ClimateRegionType.ALPINE, alpine);

	    northernTemperature.put(month, temperatures);
	}

	public static BaseTemperature getInstance()
	{
		return instance;
	}
	
	

}

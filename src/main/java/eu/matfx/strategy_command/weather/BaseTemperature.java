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
	
	//Nur als Platzhalter im Moment
	private final Map<Month, Map<ClimateRegionType, Double>> southernTemperature = new EnumMap<>(Month.class);
	
	
	private BaseTemperature()
	{
		initNorthernTemperature();
		initSouthernTemperature();
	}
	
	private void initSouthernTemperature() 
	{
		//TODO die Temperaturwerte sind noch nicht angepasst!
		addMonth(southernTemperature, Month.JANUARY,         5d,     0d,    -6d,    -8d);
	    addMonth(southernTemperature, Month.FEBRUARY,        5d,     2d,    -4d,    -7d);
	    addMonth(southernTemperature, Month.MARCH,           7d,     6d,     1d,    -4d);
	    addMonth(southernTemperature, Month.APRIL,          10d,    10d,     8d,     0d);
	    addMonth(southernTemperature, Month.MAY,            13d,    14d,    15d,     5d);
	    addMonth(southernTemperature, Month.JUNE,           16d,    18d,    19d,     9d);
	    addMonth(southernTemperature, Month.JULY,           18d,    20d,    22d,    12d);
	    addMonth(southernTemperature, Month.AUGUST,         18d,    19d,    21d,    11d);
	    addMonth(southernTemperature, Month.SEPTEMBER,      16d,    15d,    15d,     7d);
	    addMonth(southernTemperature, Month.OCTOBER,        12d,    10d,     8d,     3d);
	    addMonth(southernTemperature, Month.NOVEMBER,        8d,     5d,     2d,    -2d);
	    addMonth(southernTemperature, Month.DECEMBER,        6d,     2d,    -3d,    -6d);
	}

	private void initNorthernTemperature()
	{
	    //       Month          OCEANIC  TRANSITIONAL  CONTINENTAL  ALPINE
	    addMonth(northernTemperature, Month.JANUARY,         5d,     0d,    -6d,    -8d);
	    addMonth(northernTemperature, Month.FEBRUARY,        5d,     2d,    -4d,    -7d);
	    addMonth(northernTemperature, Month.MARCH,           7d,     6d,     1d,    -4d);
	    addMonth(northernTemperature, Month.APRIL,          10d,    10d,     8d,     0d);
	    addMonth(northernTemperature, Month.MAY,            13d,    14d,    15d,     5d);
	    addMonth(northernTemperature, Month.JUNE,           16d,    18d,    19d,     9d);
	    addMonth(northernTemperature, Month.JULY,           18d,    20d,    22d,    12d);
	    addMonth(northernTemperature, Month.AUGUST,         18d,    19d,    21d,    11d);
	    addMonth(northernTemperature, Month.SEPTEMBER,      16d,    15d,    15d,     7d);
	    addMonth(northernTemperature, Month.OCTOBER,        12d,    10d,     8d,     3d);
	    addMonth(northernTemperature, Month.NOVEMBER,        8d,     5d,     2d,    -2d);
	    addMonth(northernTemperature, Month.DECEMBER,        6d,     2d,    -3d,    -6d);
	}
	
	private void addMonth(Map<Month, Map<ClimateRegionType, Double>> map, 
			Month month, double oceanic, double transitional,
	        double continental, double alpine)
	{
	    Map<ClimateRegionType, Double> temperatures =
	            new EnumMap<>(ClimateRegionType.class);

	    temperatures.put(ClimateRegionType.OCEANIC, oceanic);
	    temperatures.put(ClimateRegionType.TRANSITIONAL, transitional);
	    temperatures.put(ClimateRegionType.CONTINENTAL, continental);
	    temperatures.put(ClimateRegionType.ALPINE, alpine);

	    map.put(month, temperatures);
	}

	public static BaseTemperature getInstance()
	{
		return instance;
	}
	
	

}

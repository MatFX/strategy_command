package eu.matfx.strategy_command.weather;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.EnumMap;
import java.util.Map;
import java.util.TreeMap;

import eu.matfx.strategy_command.util.GenericPair;
import eu.matfx.strategy_command.util.LocationDateTime;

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
	
	/**
	 * Liefert den Temperaturwert der in der Map abgelegt wurde.
	 * <br>Dieser bezieht sich immer auf den 15. des aktuellen Monats
	 * @param locationDateTime
	 * @param climateRegionType
	 * @return
	 */
	public double getBaseTemperature(LocationDateTime locationDateTime, ClimateRegionType climateRegionType)
	{
		Month month = locationDateTime.getZonedDateTime().getMonth();
		if(locationDateTime.isNorthernHemisphere())
			return this.northernTemperature.get(month).get(climateRegionType).doubleValue();
		else
			return this.southernTemperature.get(month).get(climateRegionType).doubleValue();
	}
	
	/**
	 * hier wird der Temperaturwert zurückgeliefert der sich auf das aktuelle Datum bezieht.
	 * <br>Folglich benötigt es hier eine Berechnung für die Temperaturrückgabe
	 * @param locationDateTime
	 * @param climateRegionType
	 * @return
	 */
	public double getInterpolatedBaseTemperature(LocationDateTime locationDateTime, ClimateRegionType climateRegionType)
	{
		
		double baseTemperature = getBaseTemperature(locationDateTime, climateRegionType);
		
		int dayOfMonth = locationDateTime.getZonedDateTime().getDayOfMonth();
		
		//wenn es der 15. ist, dann kann das raw Datum zurückgegeben werden
		if(dayOfMonth == 15)
			return baseTemperature;
		//ist es kleiner 15 dann muss der Wert vom Vormonat genommen werden für die Analyse
		else if(dayOfMonth < 15)
		{
			int month = getMonth(locationDateTime.getZonedDateTime(), -1);
			LocalDateTime temp = locationDateTime.localDateTime().withMonth(month).withDayOfMonth(15);
			LocationDateTime beforeLocDateTime = new LocationDateTime(temp, locationDateTime.latitude(), locationDateTime.longitude());
			
			GenericPair<Long, Long> calculatedDays = daysBetween( locationDateTime.getZonedDateTime());
			
		
			double baseTempFromBeforeMonth = getBaseTemperature(beforeLocDateTime, climateRegionType);
			
			double stepPerDay = (baseTemperature - baseTempFromBeforeMonth) / calculatedDays.getLeft().doubleValue();
			
			double increment = stepPerDay * calculatedDays.getRight().doubleValue();
			
			return baseTempFromBeforeMonth + increment;
			
			
		}
		//ist es größer 15 dann muss der Wert vom folgenden Monat verwendet werden.
		else 
		{
			int month = getMonth(locationDateTime.getZonedDateTime(), +1);
			LocalDateTime temp = locationDateTime.localDateTime().withMonth(month).withDayOfMonth(15);
			LocationDateTime afterLocDateTime = new LocationDateTime(temp, locationDateTime.latitude(), locationDateTime.longitude());
			

			GenericPair<Long, Long> calculatedDays = daysBetween(locationDateTime.getZonedDateTime());
			
			double baseTempAfterMonth = getBaseTemperature(afterLocDateTime, climateRegionType);
			
			double stepPerDay = (baseTempAfterMonth - baseTemperature) / calculatedDays.getLeft().doubleValue();
			double increment = stepPerDay * calculatedDays.getRight().doubleValue();
			return baseTemperature + increment;
			
		}
		
		
		
		
		
	}
	
	

	/**
	 * Ermittelt einmal die Tage zwischen 15. und 15. der beiden Daten (Left)
	 * <br>Anschließend noch die Tage vom Start (15.) bis zu dem Endzeitpunkt (Right)
	 * @return
	 */
	private GenericPair<Long, Long> daysBetween(ZonedDateTime current)
	{
	    ZonedDateTime start = current.withDayOfMonth(15);

	    if(current.getDayOfMonth() < 15)
	        start = start.minusMonths(1);

	    ZonedDateTime end = start.plusMonths(1);

	    return new GenericPair<Long, Long>(
	        ChronoUnit.DAYS.between(start.toLocalDate(), end.toLocalDate()),
	        ChronoUnit.DAYS.between(start.toLocalDate(), current.toLocalDate())
	    );
	}

	/**
	 * Ermittelt einen Monat von 1 bis 12, berechnet wird diese anhand des zweiten Parameters
	 * @param zonedDateTime
	 * @param modifyMonth
	 * @return
	 */
	private int getMonth(ZonedDateTime zonedDateTime, int modifyMonth) 
	{
		int currentMonth = Integer.valueOf(zonedDateTime.getMonthValue() + modifyMonth);
		if(currentMonth <= 0)
			currentMonth = 12;
		else if (currentMonth > 12)
			currentMonth = 1;
		return currentMonth;
	}

	public static BaseTemperature getInstance()
	{
		return instance;
	}
	
	

}

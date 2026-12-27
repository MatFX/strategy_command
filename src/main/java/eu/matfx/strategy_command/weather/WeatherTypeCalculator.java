package eu.matfx.strategy_command.weather;

import java.time.LocalDateTime;
import java.time.Month;


import eu.matfx.strategy_command.util.LocationDateTime;

import java.time.ZonedDateTime;

import eu.matfx.strategy_command.time.TimeOfDayTypeCalculator;
import eu.matfx.strategy_command.util.LocationDateTime;

public class WeatherTypeCalculator {
	
	private static final WeatherTypeCalculator calculator = new WeatherTypeCalculator();
	
	public static WeatherTypeCalculator getInstance()
	{
		return calculator;
	}
	
	/**
	 * Ermittelt die Jahreszeit.
	 * @return
	 */
	public static SeasonType getCalculatedSeasonType(LocationDateTime locationDateTime)
	{
		//jetzt anhand des Datum die meterologische Jahreszeit ermitteln
		Month month = locationDateTime.getZonedDateTime().getMonth();
		
		SeasonType seasonType = switch(month)
		{
			 case MARCH, APRIL, MAY            -> SeasonType.SPRING;
		     case JUNE, JULY, AUGUST           -> SeasonType.SUMMER;
		     case SEPTEMBER, OCTOBER, NOVEMBER -> SeasonType.AUTUMN;
		     case DECEMBER, JANUARY, FEBRUARY  -> SeasonType.WINTER;
		};
		return !locationDateTime.isNorthernHemisphere() ? seasonType.reverse() : seasonType;
	}
	

	public double getBaseTemperature(LocationDateTime locationDateTime, ClimateRegionType climateRegionType)
	{
		Month month = locationDateTime.getZonedDateTime().getMonth();
		
		
		
		
		return 0d;
	}
	
	public static void main(String[]args)
	{
		//Frankenberg Eder
        double lat = 51.0583;
        double lon = 8.7975;

        LocalDateTime ldt = LocalDateTime.of(2026, 12, 26, 13, 2, 0, 0);
        
        LocationDateTime locationDateTime = new LocationDateTime(ldt, lat, lon);
        
        System.out.println("SeasonType " + WeatherTypeCalculator.getInstance().getCalculatedSeasonType(locationDateTime));
        
	}
	
	
	

}

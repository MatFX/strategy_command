package eu.matfx.strategy_command.time;


import java.time.Duration;
import java.time.Instant;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;

import org.shredzone.commons.suncalc.SunTimes;
import org.shredzone.commons.suncalc.SunTimes.Twilight;

import eu.matfx.strategy_command.util.GenericPair;
import eu.matfx.strategy_command.util.LocationDateTime;

public class TimeOfDayTypeCalculator {
	
	private static final TimeOfDayTypeCalculator calculator = new TimeOfDayTypeCalculator();
	
	
	
	public static TimeOfDayTypeCalculator getInstance()
	{
		return calculator;
	}
	
	
	
	/**
	 * Es wird immer die aktuell anliegende Datum und die Uhrzeit übergeben
	 * <br>Mit der ZoneId wird der TimeOfDay Typ ermittelt.
	 * @param dateTime
	 * @return
	 */
	public GenericPair<TimeOfDay, Double> getTimeOfDayType(LocationDateTime dateTime, double latitude, double longitude)
	{
		
		ZonedDateTime zonedDateTime =  dateTime.getZonedDateTime();
		
		Instant givenDateTime = zonedDateTime.toInstant();
		ZonedDateTime startOfTheDay = zonedDateTime.toLocalDate().atStartOfDay(zonedDateTime.getZone());
		 // 1. Regulärer Sonnenauf- und -untergang
	    SunTimes sun = SunTimes.compute()
	            .on(startOfTheDay)
	            .at(latitude, longitude)
	            .twilight(Twilight.VISUAL)
	            .execute();

	    // 2. Bürgerliche Dämmerung (6° unter Horizont)
	    SunTimes civil = SunTimes.compute()
	            .on(startOfTheDay)
	            .at(latitude, longitude)
	            .twilight(Twilight.CIVIL)
	            .execute();
	    
	    Instant sunrise = sun.getRise() != null ? sun.getRise().toInstant() : null;
	    Instant sunset = sun.getSet() != null ? sun.getSet().toInstant() : null;
	    Instant morningStart = civil.getRise() != null ? civil.getRise().toInstant() : null;
	    Instant eveningEnd = civil.getSet() != null ? civil.getSet().toInstant() : null;

	    double sichtFaktor = 1.0;

	    // 3. Zustände prüfen (inkl. Schutz vor NullPointerException bei weißen Nächten)
	    if (morningStart != null && givenDateTime.isBefore(morningStart)) {
	    	sichtFaktor = 0f;
	        return new GenericPair<>(TimeOfDay.NIGHT, Double.valueOf(sichtFaktor));
	    }
	    else if (eveningEnd != null && !givenDateTime.isBefore(eveningEnd)) {
	    	sichtFaktor = 0f;
	        return new GenericPair<>(TimeOfDay.NIGHT, Double.valueOf(sichtFaktor));
	    }
	    else if (sunrise != null && givenDateTime.isBefore(sunrise)) {
	    	sichtFaktor = this.calculateLightFactor(morningStart, sunrise, givenDateTime);
		    return new GenericPair<>(TimeOfDay.DAWN, Double.valueOf(sichtFaktor));
	    }
	    else if (sunset != null && givenDateTime.isBefore(sunset)) {
	        return new GenericPair<>(TimeOfDay.DAY, Double.valueOf(sichtFaktor));
	    }
	    sichtFaktor = 1.0 - this.calculateLightFactor(sunset, eveningEnd, givenDateTime);
        return new GenericPair<>(TimeOfDay.DUSK, Double.valueOf(sichtFaktor));
	}
	
	private double calculateLightFactor(Instant start, Instant end,
	        Instant current)
	{
	    double duration = Duration.between(start, end).toMillis();
	    double elapsed = Duration.between(start, current).toMillis();

	    if (duration <= 0)
	        throw new IllegalArgumentException("Invalid time interval");

	    return Math.max(0.0, Math.min(1.0, elapsed / duration));
	}

	public static void main(String[] args) 
	{
		//Frankenberg Eder
	        double lat = 51.0583;
	        double lon = 8.7975;

	        LocalDateTime ldt = LocalDateTime.of(2026, 12, 26, 13, 2, 0, 0);
	        
	        LocationDateTime locDateTime = new LocationDateTime(ldt, lat, lon);
	        GenericPair<TimeOfDay, Double> timeOfDay = TimeOfDayTypeCalculator.getInstance().getTimeOfDayType(locDateTime, lat, lon);
	        System.out.println("time Of Day " + timeOfDay.getLeft() + " > " + timeOfDay.getRight());	  
	        
	        ldt = LocalDateTime.of(1973, 3, 26, 5,55, 0, 0);
	        
	        locDateTime = new LocationDateTime(ldt, lat, lon);
	        timeOfDay = TimeOfDayTypeCalculator.getInstance().getTimeOfDayType(locDateTime, lat, lon);
	        System.out.println("time Of Day " + timeOfDay.getLeft() + " > " + timeOfDay.getRight());	  
		        
	}

}

package eu.matfx.strategy_command.time;


import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

import org.shredzone.commons.suncalc.SunTimes;
import org.shredzone.commons.suncalc.SunTimes.Twilight;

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
	public TimeOfDay getTimeOfDayType(LocalDateTime dateTime, double latitude, double longitude)
	{
		String zoneIdString = TimezoneMapper.latLngToTimezoneString(latitude, longitude);
		ZoneId zoneId =  "unknown".equals(zoneIdString) ? ZoneId.of("UTC") : ZoneId.of(zoneIdString);
		
		ZonedDateTime zonedDateTime = ZonedDateTime.of(dateTime, zoneId);
		
		Instant givenDateTime = zonedDateTime.toInstant();
		ZonedDateTime startOfTheDay = zonedDateTime.toLocalDate().atStartOfDay(zoneId);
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


	    // 3. Zustände prüfen (inkl. Schutz vor NullPointerException bei weißen Nächten)
	    if (morningStart != null && givenDateTime.isBefore(morningStart)) {
	        return TimeOfDay.NIGHT;
	    }
	    if (eveningEnd != null && !givenDateTime.isBefore(eveningEnd)) {
	        return TimeOfDay.NIGHT;
	    }
	    if (sunrise != null && givenDateTime.isBefore(sunrise)) {
	        return TimeOfDay.DAWN;
	    }
	    if (sunset != null && givenDateTime.isBefore(sunset)) {
	        return TimeOfDay.DAY;
	    }
		
		return TimeOfDay.DUSK;
	}

	public static void main(String[] args) 
	{
		//Frankenberg Eder
	        double lat = 51.0583;
	        double lon = 8.7975;

	        LocalDateTime ldt = LocalDateTime.of(2026, 12, 26, 13, 2, 0, 0);
	        TimeOfDay timeOfDay = TimeOfDayTypeCalculator.getInstance().getTimeOfDayType(ldt, lat, lon);
	        System.out.println("time Of Day " + timeOfDay);	  
	        
	        ldt = LocalDateTime.of(1973, 3, 26, 5,25, 0, 0);
	        timeOfDay = TimeOfDayTypeCalculator.getInstance().getTimeOfDayType(ldt, lat, lon);
	        System.out.println("time Of Day " + timeOfDay);	  
	       
	}

}

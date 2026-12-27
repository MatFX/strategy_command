package eu.matfx.strategy_command.util;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

import eu.matfx.strategy_command.time.TimezoneMapper;


public record LocationDateTime(
		LocalDateTime localDateTime,
	    double latitude,
	    double longitude)
{
	    public boolean isNorthernHemisphere()
	    {
	        return latitude >= 0;
	    }
	    
	    public ZonedDateTime getZonedDateTime()
	    {

			String zoneIdString = TimezoneMapper.latLngToTimezoneString(latitude, longitude);
			ZoneId zoneId =  "unknown".equals(zoneIdString) ? ZoneId.of("UTC") : ZoneId.of(zoneIdString);
			return ZonedDateTime.of(localDateTime, zoneId);
	    }
}
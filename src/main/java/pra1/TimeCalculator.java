package pra1;

import java.time.Duration;
import java.time.LocalTime;

public class TimeCalculator {
	
	public Duration calTime(LocalTime now,LocalTime endTime) {
		if(endTime.isBefore(now)) {
			endTime = endTime.plusHours(24);
		}
		return Duration.between(now, endTime);
	}
}
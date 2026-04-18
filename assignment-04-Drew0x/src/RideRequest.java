import java.util.*;
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.*;

public class RideRequest {
	public String passengerName;
	public String pickupLocation;
	public String destination;
	public LocalDateTime requestTime;
	public LocalDateTime assignedTime;
	
    public RideRequest(String passengerName, String pickupLocation, String destination) {
    	this.passengerName = passengerName;
    	this.pickupLocation = pickupLocation;
    	this.destination = destination;
    	this.requestTime = LocalDateTime.now();
    	this.assignedTime = null;
    }

    public void assignNow() {
    	this.assignedTime = LocalDateTime.now();
    }

    public long getWaitTimeSeconds() {
		if (assignedTime != null) {
		return Duration.between(requestTime, assignedTime).getSeconds();
		} else {
		return -1;
		} 
    }
    
   public String toString() {
	    return ("Name: " + passengerName + "  PickupLocation: " + pickupLocation + 
	    "  Destination: " + destination + "  RequestTime: " + requestTime.getHour() + 
	    ":" + requestTime.getMinute() + "." + requestTime.getSecond());
   	}
    }


package ParkingLotSystem.Entity;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Payment {
    public static double calculate(Ticket ticket){
        LocalDateTime now=LocalDateTime.now();
        long hours= Duration.between(ticket.getEntryTime(),ticket.getEntryTime().plusHours(1)).toHours();
        return hours*20;
    }
}

package ParkingLotSystem.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Ticket {
    private LocalDateTime entryTime;
    private Vehicle vehicle;
    private  ParkingSpot spot;

    public Ticket( Vehicle vehicle,ParkingSpot spot) {
        this.spot=spot;
        this.vehicle = vehicle;
        this.entryTime= LocalDateTime.now();
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }
}

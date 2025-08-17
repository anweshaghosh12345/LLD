package ParkingLotSystem.Entity;
import java.util.*;

public class ParkingLot {
    private List<ParkingFloor> floors;
    public Ticket parkVehicle(Vehicle vehicle){
        for(ParkingFloor floor:floors){
            ParkingSpot spot= floor.getfreeSpot();
            if(spot!=null && spot.park(vehicle)){
                return new Ticket(vehicle,spot);
            }
        }
        System.out.println("Parking full");
        return null;
    }
    public double unparkVehicle(Ticket ticket){
        ticket.getSpot().leave();
        return Payment.calculate(ticket);
    }

    public ParkingLot(List<ParkingFloor> floors) {
        this.floors = floors;
    }
}

package ParkingLotSystem;
import ParkingLotSystem.Entity.*;

import java.util.*;

public class ParkinglotSystem {
    public static void main(String[]args) throws InterruptedException {
        List<ParkingSpot> spots=new ArrayList<>();
        for (int i=1;i<=5;i++){
            spots.add(new ParkingSpot());
        }
        ParkingFloor parkingFloor=new ParkingFloor(1,spots);
         ParkingLot parkingLot=new ParkingLot(List.of(parkingFloor));
        Vehicle car = new Car("WB-1234");
        Ticket ticket=parkingLot.parkVehicle(car);
//        Thread.sleep(8000);
        double amt=parkingLot.unparkVehicle(ticket);
        System.out.println("Pay : $"+amt);
    }
}

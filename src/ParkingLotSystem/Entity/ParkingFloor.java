package ParkingLotSystem.Entity;
import java.util.*;

public class ParkingFloor {
    private int floorNumber;
    private List<ParkingSpot>spots;
    public ParkingSpot getfreeSpot(){
        for(ParkingSpot spot:spots){
            if(!spot.getOccupied()){
                return spot;
            }
        }
        return null;
    }

    public ParkingFloor(int floorNumber,
                        List<ParkingSpot> spots) {
        this.floorNumber = floorNumber;
        this.spots = spots;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingSpot> getSpots() {
        return spots;
    }
}

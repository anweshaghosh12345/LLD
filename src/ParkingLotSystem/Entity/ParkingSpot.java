package ParkingLotSystem.Entity;

public class ParkingSpot {
    private int spotNumber;
    private Vehicle vehicle;
    private boolean isOccupied;

    public boolean park(Vehicle vehicle){
        if(!isOccupied){
            this.vehicle=vehicle;
            this.isOccupied=true;
            return true;
        }
        return false;
    }
    public void leave(){
        this.vehicle=null;
        this.isOccupied=false;
    }

    public int getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(int spotNumber) {
        this.spotNumber = spotNumber;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Boolean getOccupied() {
        return isOccupied;
    }

    public void setOccupied(Boolean occupied) {
        isOccupied = occupied;
    }
}

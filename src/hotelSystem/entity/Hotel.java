package hotelSystem.entity;
import  java.util.*;
import java.util.stream.Collectors;

public class Hotel {
    private Integer hotelId;
    private String name;
    private Address address;
    List<Room> rooms;

    public Hotel(Integer hotelId, String name,
                 Address address) {
        this.hotelId = hotelId;
        this.name = name;
        this.address = address;
        this.rooms = new ArrayList<>();
    }
    public void addRoom(Room room){
        rooms.add(room);
    }
    public List<Room> getRooms(){
        return rooms.stream().filter(Room::isAvailable)
                .collect(Collectors.toList());
    }
}

package hotelSystem;

import hotelSystem.entity.*;
import hotelSystem.service.BookingManager;

import java.time.LocalDate;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Address address=new Address("Bangalore","Karnataka","560001","India");
        Hotel hotel=new Hotel(1,"ABC Inn",address);
        Room room1=new Room(1,101, RoomType.Single,2000.00);
        Room room2=new Room(2,202,RoomType.Double,2500.00);
        hotel.addRoom(room1);
        hotel.addRoom(room2);

        Users users=new Users(1,"Anwesha","abc@gmail.com");
        BookingManager manager=new BookingManager();
        List<Room> availableRoom=hotel.getRooms();
        if (!availableRoom.isEmpty()){
            Room selectedRoom=availableRoom.get(1);
            Booking booking=manager.bookRoom(users,selectedRoom,
                    LocalDate.now(),LocalDate.now().plusDays(3));
            Payment payment=manager.makePayment(booking);
        }
        else {
            System.out.println("No Room available");
        }
    }
}
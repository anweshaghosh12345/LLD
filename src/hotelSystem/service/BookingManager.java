package hotelSystem.service;

import hotelSystem.entity.Booking;
import hotelSystem.entity.Payment;
import hotelSystem.entity.Room;
import hotelSystem.entity.Users;

import java.time.LocalDate;
import java.util.UUID;

public class BookingManager {
    public Booking bookRoom(Users users, Room room,
                            LocalDate start,LocalDate end){
        if(!room.isAvailable()){
            throw  new RuntimeException("Room is not available");
        }
        room.setAvailable(false);//room booked
        Booking booking=new Booking.BookingBuilder()
                .bookingId(UUID.randomUUID().toString())
                .startDate(start)
                .endDate(end)
                .room(room)
                .users(users)
                .calculateAmount()
                .build();
        System.out.println("Room booked successfully for "+users.getName());
        return booking;
    }
    public Payment makePayment(Booking booking){
        Payment payment=new Payment.PaymentBuilder()
                .paymentId(UUID.randomUUID().toString())
                .booking(booking)
                .build();
        System.out.println("Payment of $ "+payment.getAmount()+ " is successful");
        return payment;
    }
}

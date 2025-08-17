package hotelSystem.entity;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.Date;

public class Booking {
    private final String bookingId;
    private final Users users;
    private final Room room;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final Double totalAmount;
    private final BookingStatus bookingStatus;

    private Booking(BookingBuilder bookingBuilder) {
        this.bookingId = bookingBuilder.bookingId;
        this.users = bookingBuilder.users;
        this.room = bookingBuilder.room;
        this.startDate = bookingBuilder.startDate;
        this.endDate = bookingBuilder.endDate;
        this.totalAmount =bookingBuilder.totalAmount ;
        this.bookingStatus = bookingBuilder.status;
    }

    public static class BookingBuilder {
        private String bookingId;
        private Users users;
        private Room room;
        private LocalDate startDate;
        private  LocalDate endDate;
        private double totalAmount;
        private BookingStatus status=BookingStatus.CONFIRMED;

        public BookingBuilder bookingId(String id){
            this.bookingId=id;
            return this;
        }
        public BookingBuilder users(Users users){
            this.users=users;
            return this;
        }
        public BookingBuilder room(Room room){
            this.room=room;
            return this;
        }
        public BookingBuilder startDate(LocalDate startDate){
            this.startDate=startDate;
            return this;
        }
        public BookingBuilder endDate(LocalDate endDate){
            this.endDate=endDate;
            return this;
        }
        public BookingBuilder calculateAmount(){
            long days= ChronoUnit.DAYS.between( startDate, endDate);
            this.totalAmount= days*room.getPrice();
            return this;
        }
        public BookingBuilder status(BookingStatus status){
            this.status=status;
            return this;
        }
        public Booking build(){
            return new Booking(this);
        }
    }


    public String getBookingId() {
        return bookingId;
    }



    public Users getUsers() {
        return users;
    }


    public Room getRoom() {
        return room;
    }



    public LocalDate getStartDate() {
        return startDate;
    }


    public LocalDate getEndDate() {
        return endDate;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

}

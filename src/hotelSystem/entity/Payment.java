package hotelSystem.entity;

import java.time.LocalDate;
import java.util.Date;

public class Payment {
    private final String paymentId;
    private final Booking booking;
    private final Double amount;
    private final LocalDate paymentDate;
    private final PaymentStatus paymentStatus;

    public Payment(PaymentBuilder paymentBuilder) {
        this.paymentId = paymentBuilder.paymentId;
        this.booking = paymentBuilder.booking;
        this.amount = paymentBuilder.amount;
        this.paymentDate = paymentBuilder.paymentDate;
        this.paymentStatus = paymentBuilder.paymentStatus;
    }
    public static class PaymentBuilder{
        private  String paymentId;
        private  Booking booking;
        private  Double amount;
        private  LocalDate paymentDate=LocalDate.now();
        private  PaymentStatus paymentStatus=PaymentStatus.SUCCESS;
        public PaymentBuilder paymentId(String id){
            this.paymentId=paymentId;
            return this;
        }
        public PaymentBuilder booking(Booking booking){
            this.booking=booking;
            this.amount=booking.getTotalAmount();
            return this;
        }
        public PaymentBuilder paymentDate(LocalDate paymentDate){
            this.paymentDate=paymentDate;
            return this;
        }
        public PaymentBuilder paymentStatus(PaymentStatus status){
            this.paymentStatus=status;
            return this;
        }
        public Payment build(){
            return new Payment(this);
        }
    }
    public String getPaymentId() {
        return paymentId;
    }

    public Booking getBooking() {
        return booking;
    }

    public Double getAmount() {
        return amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
}

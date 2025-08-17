package HospitalManagementSystem.Entity;

public class Payment {
    private Double amount;
    private String method;
    private String status;

    public Payment(Double amount, String method) {
        this.amount = amount;
        this.method = method;
        this.status = "Pending";
    }
    public void markAsPaid(){
        status="Paid";
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

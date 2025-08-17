package hotelSystem.entity;

public class Address {
    private String city;
    private String stage;
    private String zipCode;
    private String country;

    public Address(String city, String stage, String zipCode, String country) {
        this.city = city;
        this.stage = stage;
        this.zipCode = zipCode;
        this.country = country;
    }
}

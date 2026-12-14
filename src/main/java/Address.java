public class Address {
    String street;
    String address;
    String country;

    public void setStreet(String street) {
        this.street = street;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Address(String street, String address, String country) {
        this.street = street;
        this.address = address;
        this.country = country;
    }

    public Address() {}

    public String getStreet() {
        return street;
    }

    public String getAddress() {
        return address;
    }

    public String getCountry() {
        return country;
    }
}

package org.shirkoubian.exampleClasses;

import org.shirkoubian.miniValidator.annotations.NotEmpty;
import org.shirkoubian.miniValidator.annotations.Pattern;
import org.shirkoubian.miniValidator.annotations.Size;

public class Address {

    @NotEmpty
    private String city;
    private String street;
    private String alley;

    @Pattern(message = "format for number is invalid", regexp = "^\\d+$")
    private String number;


    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getAlley() {
        return alley;
    }

    public void setAlley(String alley) {
        this.alley = alley;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}

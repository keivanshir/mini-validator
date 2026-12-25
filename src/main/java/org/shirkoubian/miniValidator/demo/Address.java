package org.shirkoubian.miniValidator.demo;

import org.shirkoubian.miniValidator.annotations.NotBlank;
import org.shirkoubian.miniValidator.annotations.Pattern;
import org.shirkoubian.miniValidator.annotations.groups.OnCreate;
import org.shirkoubian.miniValidator.annotations.groups.OnUpdate;

public class Address {
    @NotBlank(groups = {OnCreate.class, OnUpdate.class})
    private String city;
    @Pattern(groups = {OnCreate.class, OnUpdate.class}, regexp = "^[0-9]{5}$", message = "postal code must contain five digits")
    private String postalCode;

    public Address(String city, String postalCode) {
        this.city = city;
        this.postalCode = postalCode;
    }
}

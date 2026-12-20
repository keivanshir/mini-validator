package org.shirkoubian.exampleClasses;

import org.shirkoubian.miniValidator.annotations.*;

public class Customer {

    @NotNull
    private String name;

    @NotNull
    @Positive(message = "age can't be negative")
    @Max(message = "age can't be more than 120", max = 120)
    private Integer age;

    @Email(message = "email invalid")
    @Min(message = "email min is 8", min = 8)
    private String email;

    @Valid
    private Address address;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}

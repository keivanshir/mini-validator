package org.shirkoubian.miniValidator.demo;

import org.shirkoubian.miniValidator.annotations.Email;
import org.shirkoubian.miniValidator.annotations.NotBlank;
import org.shirkoubian.miniValidator.annotations.Positive;
import org.shirkoubian.miniValidator.annotations.Valid;
import org.shirkoubian.miniValidator.annotations.groups.OnCreate;
import org.shirkoubian.miniValidator.annotations.groups.OnUpdate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Customer extends BaseRecord {
    @NotBlank(groups = OnCreate.class)
    private String name;
    @Email(groups = {OnCreate.class, OnUpdate.class})
    private String email;
    @Positive(groups = {OnCreate.class, OnUpdate.class})
    private Integer age;
    @Valid
    private Address address;
    @Valid
    private List<Address> previousAddresses = new ArrayList<>();
    @Valid
    private Map<String, Address> namedAddresses = new LinkedHashMap<>();

    public Customer(String name, String email, Integer age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public void setAddress(Address a) {
        address = a;
    }

    public void addPreviousAddress(Address a) {
        previousAddresses.add(a);
    }

    public void addNamedAddress(String key, Address a) {
        namedAddresses.put(key, a);
    }
}

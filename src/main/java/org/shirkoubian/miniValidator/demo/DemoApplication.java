package org.shirkoubian.miniValidator.demo;

import org.shirkoubian.miniValidator.ValidatorImpl;
import org.shirkoubian.miniValidator.annotations.groups.OnCreate;
import org.shirkoubian.miniValidator.annotations.groups.OnUpdate;
import org.shirkoubian.miniValidator.validation.ValidatorRegistry;

public final class DemoApplication {
    public static void main(String[] args) {
        ValidatorRegistry registry = new ValidatorRegistry();
        registry.register(org.shirkoubian.miniValidator.demo.annotations.Even.class, new EvenValidator());
        ValidatorImpl validator = new ValidatorImpl(registry);

        Customer customer = new Customer(" ", "not-an-email", -4);
        customer.setAddress(new Address("", "12"));
        customer.addPreviousAddress(new Address("Berlin", "abc"));

        System.out.println("CREATE:\n" + validator.validate(customer, OnCreate.class));
        System.out.println("UPDATE:\n" + validator.validate(customer, OnUpdate.class));
    }
}

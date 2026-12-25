package org.shirkoubian;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import org.shirkoubian.exampleClasses.Address;
import org.shirkoubian.exampleClasses.Customer;
import org.shirkoubian.exampleClasses.Order;
import org.shirkoubian.miniValidator.ValidatorImpl;
import org.shirkoubian.miniValidator.annotations.NotNull;
import org.shirkoubian.miniValidator.validation.ValidatorRegistry;

import java.util.ArrayList;
import java.util.List;

/**
 * Unit test for simple App.
 */
public class AppTest extends TestCase {
    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    public AppTest(String testName) {
        super( testName );
    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite() {
        return new TestSuite( AppTest.class );
    }

    /**
     * Rigourous Test :-)
     */
    public void testApp() throws IllegalAccessException {

        ValidatorRegistry registry = new ValidatorRegistry();
        ValidatorImpl validator = new ValidatorImpl(registry);

        Order order = new Order();
        order.setProducts(List.of());
        Address address = new Address();
        address.setCity(null);
        address.setAlley("Mahdieh");
        address.setStreet("Amir Kabir");
        address.setNumber("2569");
        Customer customer = new Customer();
        customer.setAddress(address);
        customer.setName("Keivan");
        customer.setEmail("25@mg");
        customer.setAge(160);

        List<Order> orders = new ArrayList<>();
        orders.add(order);
        customer.setOrders(orders);

        System.out.println("customer object error: " + validator.validate(customer));
//        System.out.println("address object error: " + validator.validate(address));
        System.out.println("order object error: " + validator.validate(order));
        assertFalse(validator.validate(customer).isValid());
//        assertFalse(validator.validate(address).isValid());
        assertFalse(validator.validate(order).isValid());
    }
}

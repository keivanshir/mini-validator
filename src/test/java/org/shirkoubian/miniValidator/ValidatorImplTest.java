package org.shirkoubian.miniValidator;

import org.junit.jupiter.api.Test;
import org.shirkoubian.miniValidator.annotations.*;
import org.shirkoubian.miniValidator.annotations.groups.OnCreate;
import org.shirkoubian.miniValidator.annotations.groups.OnUpdate;
import org.shirkoubian.miniValidator.demo.Address;
import org.shirkoubian.miniValidator.validation.ValidationResult;
import org.shirkoubian.miniValidator.validation.ValidatorRegistry;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ValidatorImplTest {
    private final ValidatorImpl validator = new ValidatorImpl(new ValidatorRegistry());

    static class Parent {
        @NotNull
        Long inherited = null;
    }

    static class Child extends Parent {
        @NotBlank
        String name = " ";
        @Valid
        Address address = new Address("", "bad");
        @Valid
        List<Address> addresses = Arrays.asList(new Address("", "x"), new Address("Paris", "12345"));
        @Valid
        Map<String, Address> map = Collections.singletonMap("home", new Address("", "x"));
        @Valid
        Address[] array = {new Address("", "x")};
        @Valid
        Optional<Address> optional = Optional.of(new Address("", "x"));
        @Valid
        List<List<Address>> nested = Collections.singletonList(Collections.singletonList(new Address("", "x")));
    }

    @Test
    void collectsErrorsAndTraversesNestedStructuresAndSuperclass() {
        ValidationResult r = validator.validate(new Child());
        assertFalse(r.isValid());
        assertTrue(r.getErrors().stream().anyMatch(e -> e.getField().equals("inherited")));
        assertTrue(r.getErrors().stream().anyMatch(e -> e.getField().equals("address.city")));
        assertTrue(r.getErrors().stream().anyMatch(e -> e.getField().equals("addresses[0].city")));
        assertTrue(r.getErrors().stream().anyMatch(e -> e.getField().equals("map[home].city")));
        assertTrue(r.getErrors().stream().anyMatch(e -> e.getField().equals("array[0].city")));
        assertTrue(r.getErrors().stream().anyMatch(e -> e.getField().equals("optional.city")));
        assertTrue(r.getErrors().stream().anyMatch(e -> e.getField().equals("nested[0][0].city")));
    }

    interface Create extends OnCreate {
    }

    static class Grouped {
        @NotBlank(groups = OnCreate.class)
        String name = " ";
    }

    @Test
    void validationGroupsAndGroupInheritanceWork() {
        Grouped g = new Grouped();
        assertTrue(validator.validate(g, OnUpdate.class).isValid());
        assertFalse(validator.validate(g, Create.class).isValid());
    }

    static class Numeric {
        @Min(value = "10")
        Integer intValue = 9;
        @Max(value = "20")
        BigDecimal decimal = new BigDecimal("21");
        @Positive
        Long positive = -1L;
    }

    @Test
    void numericValidatorsSupportNumberTypes() {
        ValidationResult r = validator.validate(new Numeric());
        assertEquals(3, r.getErrorCount());
    }

    static class Sizes {
        @Size(min = 1, max = 2)
        String[] array = {"a", "b", "c"};
        @NotEmpty
        Map<String, String> map = new HashMap<>();
    }

    @Test
    void sizeAndNotEmptySupportArraysAndMaps() {
        assertEquals(1, validator.validate(new Sizes()).getErrorCount());
    }

    static class Node {
        @Valid
        Node next;
        @NotNull
        String value = "ok";
    }

    @Test
    void circularReferencesDoNotOverflow() {
        Node n = new Node();
        n.next = n;
        assertTrue(validator.validate(n).isValid());
    }

    static class WrongGeneric {
        @Valid
        List<Address> addresses;

        WrongGeneric() {
            List raw = new ArrayList();
            raw.add("not an Address");
            addresses = raw;
        }
    }

    @Test
    void detectsUncheckedGenericCollectionContents() {
        ValidationResult r = validator.validate(new WrongGeneric());
        assertTrue(r.getErrors().stream().anyMatch(e -> "TYPE_MISMATCH".equals(e.getAnnotation())));
    }

    record RecordDto(@NotBlank String name) {
    }

    @Test
    void supportsRecordComponents() {
        assertFalse(validator.validate(new RecordDto(" ")).isValid());
    }

    @Test
    void nullRootIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate(null));
    }
}

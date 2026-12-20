package org.shirkoubian.exampleClasses;

import org.shirkoubian.miniValidator.annotations.Size;

import java.util.ArrayList;
import java.util.List;

public class Order {

    @Size(message = "products should be between 1 and 10", min = 1, max = 10)
    private List<String> products = new ArrayList<>();

    public List<String> getProducts() {
        return products;
    }

    public void setProducts(List<String> products) {
        this.products = products;
    }
}

package com.enterprise.legacy.repository;

import com.enterprise.legacy.model.Customer;
import com.enterprise.legacy.model.CustomerTier;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CustomerRepository {
    private final Map<Long, Customer> store = new HashMap<>();

    public CustomerRepository() {
        store.put(1L, new Customer(1L, "Aarav Sharma", "aarav@acme-corp.example", CustomerTier.VIP, "US-EAST"));
        store.put(2L, new Customer(2L, "Priya Nair", "priya@globex.example", CustomerTier.GOLD, "EU-WEST"));
        store.put(3L, new Customer(3L, "Legacy Guest Account", null, CustomerTier.STANDARD, "US-EAST"));
    }

    public Optional<Customer> findById(long customerId) {
        return Optional.ofNullable(store.get(customerId));
    }
}

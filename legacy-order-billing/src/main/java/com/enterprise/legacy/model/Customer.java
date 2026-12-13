package com.enterprise.legacy.model;

public class Customer {
    private long customerId;
    private String fullName;
    private String email; // Nullable for legacy guest accounts!
    private CustomerTier tier;
    private String region;

    public Customer(long customerId, String fullName, String email, CustomerTier tier, String region) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.email = email;
        this.tier = tier;
        this.region = region;
    }

    public long getCustomerId() { return customerId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public CustomerTier getTier() { return tier; }
    public String getRegion() { return region; }
}

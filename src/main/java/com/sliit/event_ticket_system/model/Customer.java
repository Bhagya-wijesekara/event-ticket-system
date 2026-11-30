package com.sliit.event_ticket_system.model;

public class Customer extends User {
    public Customer(String userId, String name, String email, String password) {
        super(userId, name, email, password, "CUSTOMER");
    }

    @Override
    public String getDashboardUrl() {
        return "/events";
    }
}
package com.sliit.event_ticket_system.model;

public class Admin extends User {
    public Admin(String userId, String name, String email, String password) {
        super(userId, name, email, password, "ADMIN");
    }

    @Override
    public String getDashboardUrl() {
        return "/admin/dashboard";
    }
}
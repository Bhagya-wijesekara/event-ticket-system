package com.sliit.event_ticket_system.model;

public class Organizer extends User {
    public Organizer(String userId, String name, String email, String password) {
        super(userId, name, email, password, "ORGANIZER");
    }

    @Override
    public String getDashboardUrl() {
        return "/organizer/dashboard";
    }
}
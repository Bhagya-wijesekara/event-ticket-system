package com.sliit.event_ticket_system.model;

public class Event {
    private String eventId;
    private String title;
    private String category;
    private String date;
    private String time;
    private String venue;
    private double ticketPrice;
    private int totalSeats;
    private int availableSeats;
    private String organizerEmail;

    public Event() {
    }

    public Event(String eventId, String title, String category, String date, String time,
                 String venue, double ticketPrice, int totalSeats, int availableSeats, String organizerEmail) {
        this.eventId = eventId;
        this.title = title;
        this.category = category;
        this.date = date;
        this.time = time;
        this.venue = venue;
        this.ticketPrice = ticketPrice;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.organizerEmail = organizerEmail;
    }

    // Text file ekata save karanna format karana method eka
    public String toFileString() {
        return eventId + "|" + title + "|" + category + "|" + date + "|" + time + "|" +
                venue + "|" + ticketPrice + "|" + totalSeats + "|" + availableSeats + "|" + organizerEmail;
    }

    // Text file eken kiyawaddi ayeth Event object ekak hadana method eka
    public static Event fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 10) return null;
        return new Event(
                parts[0],
                parts[1],
                parts[2],
                parts[3],
                parts[4],
                parts[5],
                Double.parseDouble(parts[6]),
                Integer.parseInt(parts[7]),
                Integer.parseInt(parts[8]),
                parts[9]
        );
    }

    // Getters and Setters (Encapsulation)
    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public String getOrganizerEmail() { return organizerEmail; }
    public void setOrganizerEmail(String organizerEmail) { this.organizerEmail = organizerEmail; }
}
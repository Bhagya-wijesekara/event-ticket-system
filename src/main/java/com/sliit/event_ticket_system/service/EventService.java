package com.sliit.event_ticket_system.service;

import com.sliit.event_ticket_system.model.Event;
import com.sliit.event_ticket_system.util.FileHandler;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class EventService {
    private static final String FILE_NAME = "events.txt";

    // Aluth event ekak create kirima (CREATE)
    public void createEvent(String title, String category, String date, String time,
                            String venue, double ticketPrice, int totalSeats, String organizerEmail) {
        String eventId = "EVT-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Event event = new Event(eventId, title, category, date, time, venue, ticketPrice, totalSeats, totalSeats, organizerEmail);
        FileHandler.appendToFile(FILE_NAME, event.toFileString());
    }

    // Okkoma events tika ganna method eka (READ)
    public List<Event> getAllEvents() {
        List<String> lines = FileHandler.readFromFile(FILE_NAME);
        List<Event> events = new ArrayList<>();
        for (String line : lines) {
            Event event = Event.fromFileString(line);
            if (event != null) {
                events.add(event);
            }
        }
        return events;
    }

    // Adala organizer ge events tika witharak ganna method eka
    public List<Event> getEventsByOrganizer(String organizerEmail) {
        List<Event> allEvents = getAllEvents();
        List<Event> myEvents = new ArrayList<>();
        for (Event e : allEvents) {
            if (e.getOrganizerEmail().equalsIgnoreCase(organizerEmail)) {
                myEvents.add(e);
            }
        }
        return myEvents;
    }

    // Event ID eken eka event ekak hoyaganna method eka
    public Event getEventById(String eventId) {
        for (Event e : getAllEvents()) {
            if (e.getEventId().equals(eventId)) {
                return e;
            }
        }
        return null;
    }

    // Event ekak update kirima (UPDATE)
    public void updateEvent(Event updatedEvent) {
        List<Event> allEvents = getAllEvents();
        List<String> updatedLines = new ArrayList<>();
        for (Event e : allEvents) {
            if (e.getEventId().equals(updatedEvent.getEventId())) {
                updatedLines.add(updatedEvent.toFileString());
            } else {
                updatedLines.add(e.toFileString());
            }
        }
        FileHandler.overwriteFile(FILE_NAME, updatedLines);
    }

    // Event ekak delete kirima (DELETE)
    public void deleteEvent(String eventId) {
        List<Event> allEvents = getAllEvents();
        List<String> updatedLines = new ArrayList<>();
        for (Event e : allEvents) {
            if (!e.getEventId().equals(eventId)) {
                updatedLines.add(e.toFileString());
            }
        }
        FileHandler.overwriteFile(FILE_NAME, updatedLines);
    }
}
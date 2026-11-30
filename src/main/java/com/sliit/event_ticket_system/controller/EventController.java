package com.sliit.event_ticket_system.controller;

import com.sliit.event_ticket_system.model.Event;
import com.sliit.event_ticket_system.model.User;
import com.sliit.event_ticket_system.service.EventService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EventController {

    @Autowired
    private EventService eventService;

    // 1. CUSTOMER DASHBOARD (Okkoma Events pennanawa)
    @GetMapping({"/customer/dashboard", "/events"})
    public String customerDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/login";

        model.addAttribute("user", user);
        model.addAttribute("events", eventService.getAllEvents());
        return "customer-dashboard";
    }
    // 2. ORGANIZER DASHBOARD (Thamange Events balanna & aluth ewa hadanna)
    @GetMapping("/organizer/dashboard")
    public String organizerDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/login";

        model.addAttribute("user", user);
        model.addAttribute("myEvents", eventService.getEventsByOrganizer(user.getEmail()));
        return "organizer-dashboard";
    }

    // 3. ADMIN DASHBOARD (Okkoma Events manage karanna)
    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/login";

        model.addAttribute("user", user);
        model.addAttribute("events", eventService.getAllEvents());
        return "admin-dashboard";
    }

    // CREATE EVENT (Organizer)
    @PostMapping("/events/create")
    public String createEvent(@RequestParam String title,
                              @RequestParam String category,
                              @RequestParam String date,
                              @RequestParam String time,
                              @RequestParam String venue,
                              @RequestParam double ticketPrice,
                              @RequestParam int totalSeats,
                              HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/login";

        eventService.createEvent(title, category, date, time, venue, ticketPrice, totalSeats, user.getEmail());
        return "redirect:/organizer/dashboard?created";
    }

    // OPEN EDIT EVENT PAGE
    @GetMapping("/events/edit/{id}")
    public String showEditPage(@PathVariable("id") String eventId, HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/login";

        Event event = eventService.getEventById(eventId);
        model.addAttribute("event", event);
        model.addAttribute("user", user);
        return "edit-event";
    }

    // UPDATE EVENT
    @PostMapping("/events/update")
    public String updateEvent(@RequestParam String eventId,
                              @RequestParam String title,
                              @RequestParam String category,
                              @RequestParam String date,
                              @RequestParam String time,
                              @RequestParam String venue,
                              @RequestParam double ticketPrice,
                              @RequestParam int totalSeats,
                              HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/login";

        Event existing = eventService.getEventById(eventId);
        if (existing != null) {
            existing.setTitle(title);
            existing.setCategory(category);
            existing.setDate(date);
            existing.setTime(time);
            existing.setVenue(venue);
            existing.setTicketPrice(ticketPrice);
            existing.setTotalSeats(totalSeats);
            existing.setAvailableSeats(totalSeats);
            eventService.updateEvent(existing);
        }

        if (user.getRole().equals("ADMIN")) {
            return "redirect:/admin/dashboard?updated";
        }
        return "redirect:/organizer/dashboard?updated";
    }

    // DELETE EVENT
    @GetMapping("/events/delete/{id}")
    public String deleteEvent(@PathVariable("id") String eventId, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/login";

        eventService.deleteEvent(eventId);

        if (user.getRole().equals("ADMIN")) {
            return "redirect:/admin/dashboard?deleted";
        }
        return "redirect:/organizer/dashboard?deleted";
    }
}
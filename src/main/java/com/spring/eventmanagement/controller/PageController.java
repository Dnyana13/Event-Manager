package com.spring.eventmanagement.controller;

import com.spring.eventmanagement.entity.Event;
import com.spring.eventmanagement.repository.EventRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
public class PageController {

    private final EventRepository eventRepository;

    public PageController(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        // quick stats
        long totalEvents = eventRepository.count();
        long upcomingCount = eventRepository.countByDateGreaterThanEqual(LocalDate.now());
        long openCount = eventRepository.countByStatusIgnoreCase("OPEN");

        // next few upcoming events
        List<Event> upcoming = eventRepository
                .findTop6ByDateGreaterThanEqualOrderByDateAsc(LocalDate.now());

        model.addAttribute("totalEvents", totalEvents);
        model.addAttribute("upcomingCount", upcomingCount);
        model.addAttribute("openCount", openCount);
        model.addAttribute("upcoming", upcoming);

        return "home"; // now shows Home page first
    }

    @GetMapping("/gallery")
    public String gallery() {
        return "gallery";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}

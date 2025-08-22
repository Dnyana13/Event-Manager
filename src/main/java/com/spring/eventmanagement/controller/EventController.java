package com.spring.eventmanagement.controller;

import com.spring.eventmanagement.entity.Event;
import com.spring.eventmanagement.repository.EventRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/events")
public class EventController {

    private final EventRepository eventRepository;

    public EventController(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // list
    @GetMapping
    public String listEvents(Model model) {
        model.addAttribute("events", eventRepository.findAll());
        return "event-list";
    }

    // create form
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("event", new Event());
        return "event-form";
    }

    // save new
    @PostMapping("/save")
    public String saveEvent(@Valid @ModelAttribute("event") Event event, BindingResult result) {
        if (result.hasErrors()) {
            return "event-form";
        }
        eventRepository.save(event);
        return "redirect:/events";
    }

    // edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        eventRepository.findById(id).ifPresent(e -> model.addAttribute("event", e));
        return "event-form";
    }

    // delete
    @GetMapping("/delete/{id}")
    public String deleteEvent(@PathVariable("id") Long id) {
        eventRepository.deleteById(id);
        return "redirect:/events";
    }

    // search
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {
        List<Event> events = (keyword == null || keyword.isBlank())
                ? eventRepository.findAll()
                : eventRepository.findByTitleContainingIgnoreCase(keyword);
        model.addAttribute("events", events);
        model.addAttribute("keyword", keyword);
        return "event-list";
    }
}

package com.spring.eventmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String title;

    @NotNull
    private LocalDate date;

    @NotBlank
    private String venue;

    @Min(1)
    private int capacity;

    @Size(max = 200)
    private String status;   // e.g., PLANNED, OPEN, CLOSED

    @Column(length = 1000)
    private String description;

    public Event() {}

    public Event(Long id, String title, LocalDate date, String venue, int capacity, String status, String description) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.venue = venue;
        this.capacity = capacity;
        this.status = status;
        this.description = description;
    }

    // getters/setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", date=" + date +
                ", venue='" + venue + '\'' +
                ", capacity=" + capacity +
                ", status='" + status + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

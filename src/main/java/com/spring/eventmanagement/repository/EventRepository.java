package com.spring.eventmanagement.repository;

import com.spring.eventmanagement.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.time.LocalDate;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByTitleContainingIgnoreCase(String keyword);
    
    List<Event> findTop6ByDateGreaterThanEqualOrderByDateAsc(LocalDate date);
    long countByDateGreaterThanEqual(LocalDate date);
    long countByStatusIgnoreCase(String status);
}

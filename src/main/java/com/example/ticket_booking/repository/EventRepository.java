package com.example.ticket_booking.repository;

import com.example.ticket_booking.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

// That's it! Just ONE line of real code.
// By extending JpaRepository, Spring automatically gives you:
//   - findAll()        → SELECT * FROM event
//   - findById(id)     → SELECT * FROM event WHERE id = ?
//   - save(event)      → INSERT INTO event (...) VALUES (...)
//   - deleteById(id)   → DELETE FROM event WHERE id = ?
// You don't write ANY SQL. Spring does it for you!


public interface EventRepository extends JpaRepository<Event, Long> {

}

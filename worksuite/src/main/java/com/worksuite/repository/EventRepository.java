package com.worksuite.repository;
import com.worksuite.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EventRepository extends JpaRepository<Event, Long> {}

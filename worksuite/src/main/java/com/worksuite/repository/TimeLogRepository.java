package com.worksuite.repository;
import com.worksuite.entity.TimeLog;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TimeLogRepository extends JpaRepository<TimeLog, Long> {}

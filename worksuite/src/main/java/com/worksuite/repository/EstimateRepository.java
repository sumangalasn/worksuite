package com.worksuite.repository;
import com.worksuite.entity.Estimate;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EstimateRepository extends JpaRepository<Estimate, Long> {}

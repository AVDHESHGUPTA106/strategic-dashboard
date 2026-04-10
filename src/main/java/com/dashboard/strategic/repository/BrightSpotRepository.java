package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.BrightSpot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BrightSpotRepository extends JpaRepository<BrightSpot, Long> {

    List<BrightSpot> findByReportingPeriod(String reportingPeriod);

    Optional<BrightSpot> findTopByOrderByIdDesc();
}

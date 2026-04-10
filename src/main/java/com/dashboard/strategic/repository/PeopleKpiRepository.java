package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.PeopleKpi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeopleKpiRepository extends JpaRepository<PeopleKpi, Long> {

    List<PeopleKpi> findByReportingPeriod(String reportingPeriod);
}

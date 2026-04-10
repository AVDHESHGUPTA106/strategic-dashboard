package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.StrategicInitiative;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StrategicInitiativeRepository extends JpaRepository<StrategicInitiative, Long> {

    List<StrategicInitiative> findByOverallStatus(StrategicInitiative.InitiativeStatus status);

    List<StrategicInitiative> findByIsEsgCompliantTrue();

    List<StrategicInitiative> findByIsTechnologyTrue();

    List<StrategicInitiative> findByIsInnovationTrue();

    List<StrategicInitiative> findByDomainIgnoreCase(String domain);
}

package com.dashboard.strategic.repository;

import com.dashboard.strategic.entity.LeadershipAction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeadershipActionRepository extends JpaRepository<LeadershipAction, Long> {

    List<LeadershipAction> findByPriorityOrderByDisplayOrderAsc(LeadershipAction.Priority priority);

    List<LeadershipAction> findAllByOrderByDisplayOrderAsc();
}

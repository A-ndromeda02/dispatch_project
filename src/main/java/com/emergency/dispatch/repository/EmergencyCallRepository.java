package com.emergency.dispatch.repository;

import com.emergency.dispatch.model.EmergencyCall;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EmergencyCallRepository extends JpaRepository<EmergencyCall, Long> {

    // Custom INNER JOIN query - required by assignment
    @Query("SELECT c FROM EmergencyCall c INNER JOIN c.dispatcherUser d")
    List<EmergencyCall> findAllCallsWithDispatcher();
}

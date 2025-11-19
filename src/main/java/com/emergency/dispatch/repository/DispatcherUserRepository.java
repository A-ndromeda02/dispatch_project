package com.emergency.dispatch.repository;

import com.emergency.dispatch.model.DispatcherUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DispatcherUserRepository extends JpaRepository<DispatcherUser, Long> {

}

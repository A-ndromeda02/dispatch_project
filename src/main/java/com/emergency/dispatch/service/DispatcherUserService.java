package com.emergency.dispatch.service;

import com.emergency.dispatch.model.DispatcherUser;
import java.util.List;

public interface DispatcherUserService {

    List<DispatcherUser> findAll();

    DispatcherUser findById(Long id);

    DispatcherUser save(DispatcherUser user);

    DispatcherUser update(Long id, DispatcherUser updated);
}

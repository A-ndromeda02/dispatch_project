package com.emergency.dispatch.service;

import com.emergency.dispatch.model.DispatcherUser;
import com.emergency.dispatch.repository.DispatcherUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DispatcherUserServiceImpl implements DispatcherUserService {

    private final DispatcherUserRepository repository;

    public DispatcherUserServiceImpl(DispatcherUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<DispatcherUser> findAll() {
        return repository.findAll();
    }

    @Override
    public DispatcherUser findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public DispatcherUser save(DispatcherUser user) {
        return repository.save(user);
    }

    @Override
    public DispatcherUser update(Long id, DispatcherUser updated) {
        DispatcherUser existing = findById(id);
        if (existing == null) return null;

        existing.setName(updated.getName());
        existing.setRole(updated.getRole());
        existing.setPhone(updated.getPhone());

        return repository.save(existing);
    }
}

package com.emergency.dispatch.service;

import com.emergency.dispatch.model.EmergencyCall;
import com.emergency.dispatch.repository.EmergencyCallRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmergencyCallServiceImpl implements EmergencyCallService {

    private final EmergencyCallRepository repository;

    public EmergencyCallServiceImpl(EmergencyCallRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<EmergencyCall> findAll() {
        return repository.findAll();
    }

    @Override
    public EmergencyCall findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public EmergencyCall save(EmergencyCall call) {
        return repository.save(call);
    }

    @Override
    public EmergencyCall update(Long id, EmergencyCall updated) {
        EmergencyCall existing = findById(id);
        if (existing == null) return null;

        existing.setCallerName(updated.getCallerName());
        existing.setLocation(updated.getLocation());
        existing.setType(updated.getType());
        existing.setPriority(updated.getPriority());
        existing.setDispatcherUser(updated.getDispatcherUser());

        return repository.save(existing);
    }

    @Override
    public List<EmergencyCall> findAllWithDispatcher() {
        return repository.findAllCallsWithDispatcher();
    }
}

package com.emergency.dispatch.service;

import com.emergency.dispatch.model.EmergencyCall;
import java.util.List;

public interface EmergencyCallService {

    List<EmergencyCall> findAll();

    EmergencyCall findById(Long id);

    EmergencyCall save(EmergencyCall call);

    EmergencyCall update(Long id, EmergencyCall updated);

    List<EmergencyCall> findAllWithDispatcher();
}

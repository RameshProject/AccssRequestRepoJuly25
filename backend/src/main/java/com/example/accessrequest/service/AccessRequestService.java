package com.example.accessrequest.service;

import com.example.accessrequest.dto.CreateAccessRequestRequest;
import com.example.accessrequest.entity.AccessRequest;
import com.example.accessrequest.repository.AccessRequestRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccessRequestService {
    private final AccessRequestRepository repository;

    public AccessRequestService(AccessRequestRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public AccessRequest create(@Valid CreateAccessRequestRequest request) {
        AccessRequest entity = new AccessRequest();
        entity.setAccount(request.getAccount());
        entity.setEntitlement(request.getEntitlement());
        entity.setJustification(request.getJustification());
        return repository.save(entity);
    }

    public List<AccessRequest> findAll() {
        return repository.findAll();
    }
}

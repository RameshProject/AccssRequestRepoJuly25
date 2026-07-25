package com.example.accessrequest.controller;

import com.example.accessrequest.dto.AccessRequestResponse;
import com.example.accessrequest.dto.CreateAccessRequestRequest;
import com.example.accessrequest.entity.AccessRequest;
import com.example.accessrequest.service.AccessRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AccessRequestController {
    private final AccessRequestService service;

    public AccessRequestController(AccessRequestService service) {
        this.service = service;
    }

    @PostMapping("/request")
    public ResponseEntity<AccessRequestResponse> create(@Valid @RequestBody CreateAccessRequestRequest request) {
        AccessRequest entity = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(AccessRequestResponse.fromEntity(entity));
    }

    @GetMapping("/requests")
    public List<AccessRequest> findAll() {
        return service.findAll();
    }
}

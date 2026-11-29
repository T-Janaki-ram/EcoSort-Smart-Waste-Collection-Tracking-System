package com.ecosort.controller;

import com.ecosort.dto.RequestDto;
import com.ecosort.entity.CollectionRequest;
import com.ecosort.service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*") // Allows all frontend origins to talk to this controller
public class RequestController {

    @Autowired
    private RequestService requestService;

    @PostMapping("/create/{userId}")
    public ResponseEntity<CollectionRequest> createRequest(
            @PathVariable Long userId,
            @RequestBody RequestDto requestDto) {
        CollectionRequest created = requestService.createRequest(userId, requestDto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/all")
    public ResponseEntity<List<CollectionRequest>> getAllRequests() {
        return ResponseEntity.ok(requestService.getAllRequests());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CollectionRequest>> getRequestsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(requestService.getRequestsByUser(userId));
    }
    @PutMapping("/update-status/{id}")
    public ResponseEntity<CollectionRequest> updateStatus(
            @PathVariable Long id, 
            @RequestParam String status) {
        CollectionRequest updated = requestService.updateStatus(id, status);
        return ResponseEntity.ok(updated);
    }
}
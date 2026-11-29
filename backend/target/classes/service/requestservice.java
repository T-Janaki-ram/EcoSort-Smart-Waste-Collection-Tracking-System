package com.ecosort.service;

import com.ecosort.entity.CollectionRequest;
import com.ecosort.entity.User;
import com.ecosort.entity.WasteCategory;
import com.ecosort.repository.CollectionRequestRepository;
import com.ecosort.repository.UserRepository;
import com.ecosort.repository.WasteCategoryRepository;
import com.ecosort.dto.RequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestService {

    @Autowired
    private CollectionRequestRepository requestRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WasteCategoryRepository categoryRepository;

    public CollectionRequest createRequest(Long userId, RequestDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        WasteCategory category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Waste category not found"));

        CollectionRequest request = new CollectionRequest();
        request.setUser(user);
        request.setCategory(category);
        request.setLocation(dto.getLocation());
        request.setDescription(dto.getDescription());
        request.setPriority(dto.getPriority() != null ? dto.getPriority() : "MEDIUM");
        request.setStatus("SUBMITTED");

        return requestRepository.save(request);
    }

    public List<CollectionRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public List<CollectionRequest> getRequestsByUser(Long userId) {
        return requestRepository.findByUserId(userId);
    }

    public CollectionRequest updateStatus(Long id, String status) {
        CollectionRequest request = requestRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));
        request.setStatus(status);
        return requestRepository.save(request);
    }
}

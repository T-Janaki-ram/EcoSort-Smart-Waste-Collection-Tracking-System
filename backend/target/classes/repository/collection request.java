package com.ecosort.repository;

import com.ecosort.entity.CollectionRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CollectionRequestRepository extends JpaRepository<CollectionRequest, Long> {
    List<CollectionRequest> findByUserId(Long userId);
    List<CollectionRequest> findByAssignedStaffId(Long staffId);
    List<CollectionRequest> findByStatus(String status);
}

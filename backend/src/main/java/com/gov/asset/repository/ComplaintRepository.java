package com.gov.asset.repository;

import com.gov.asset.model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByClientId(Long clientId);
}

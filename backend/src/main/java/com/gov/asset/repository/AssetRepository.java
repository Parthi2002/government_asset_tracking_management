package com.gov.asset.repository;

import com.gov.asset.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    List<Asset> findByClientId(String clientId);

    List<Asset> findByDepartmentName(String deptName);
}

package com.gov.asset.service;

import com.gov.asset.model.Asset;
import com.gov.asset.model.Department;
import com.gov.asset.repository.AssetRepository;
import com.gov.asset.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssetService {
    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    public Asset registerAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    public void deleteAsset(Long id) {
        assetRepository.deleteById(id);
    }

    public List<Asset> getAssetsByClient(String clientId) {
        return assetRepository.findByClientId(clientId);
    }

    public Asset updateStatus(Long id, String status) {
        Asset asset = assetRepository.findById(id).orElseThrow();
        asset.setStatus(status);
        return assetRepository.save(asset);
    }
}

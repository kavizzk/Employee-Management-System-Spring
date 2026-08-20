package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.employee.entity.AssetRequest;
import com.employee.repository.AssetRepository;

@Service
public class AssetService {
	@Autowired
	private AssetRepository assetRepository;
	public AssetRequest requestAsset(AssetRequest assetRequest) {
		assetRequest.setStatus("PENDING");
		return assetRepository.save(assetRequest);
	}
	public AssetRequest updateAsset(AssetRequest assetRequest) {
		return assetRepository.save(assetRequest);
	}
	public void deleteAsset(Integer id) {

		AssetRequest asset = assetRepository.findById(id).orElse(null);

		if(asset != null &&
				"DELIVERED".equals(asset.getStatus())) {

			throw new RuntimeException("Delivered asset cannot be deleted");
		}

		assetRepository.deleteById(id);
	}
	public AssetRequest getAssetById(Integer id) {
		return assetRepository.findById(id).orElse(null);
	}
	public List<AssetRequest> getAllAssets() {
		return assetRepository.findAll();
	}
	public List<AssetRequest> getAssetByStatus(String status) {
		return assetRepository.findByStatus(status);
	}
	public List<AssetRequest> getAssetByEmployee(Integer id) {
		return assetRepository.findByEmployeeId(id);
	}
	public void approveAsset(Integer id) {

	    AssetRequest asset = assetRepository.findById(id).orElse(null);

	    if(asset != null){
	        asset.setStatus("Approved");
	        assetRepository.save(asset);
	    }
	}
	public void rejectAsset(Integer id) {

	    AssetRequest asset = assetRepository.findById(id).orElse(null);

	    if(asset != null){
	        asset.setStatus("Rejected");
	        assetRepository.save(asset);
	    }
	}
	public void deliverAsset(Integer id) {

	    AssetRequest asset = assetRepository.findById(id).orElse(null);

	    if(asset != null){
	        asset.setStatus("Delivered");
	        assetRepository.save(asset);
	    }
	}
	public long pendingAssets() {
		return assetRepository.countByStatus("PENDING");
	}
	public Page<AssetRequest> getAssets(int page){
		return assetRepository.findAll(PageRequest.of(page,5));

	}
	public long deliveredAssets() {
	    return assetRepository.countByStatus("Delivered");
	}

	public long validatedRequests() {
	    return assetRepository.countByStatus("Approved")+ assetRepository.countByStatus("Delivered");
	}
	public long rejectedAssets() {
	    return assetRepository.countByStatus("Rejected");
	}

}

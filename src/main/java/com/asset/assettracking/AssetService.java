package com.asset.assettracking;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssetService {
	
	@Autowired
	private AssetRepository repo;

	public Asset createAsset(Asset asset)
	{
		 return repo.save(asset);
	}
	
	public List<Asset> getAllAsset()
	{
		
		return repo.findByIsDeletedFalse();
		
	}
	
	public Asset getAssetById(Long id) {
	    return repo.findById(id).filter(a->!a.isDeleted())
	               .orElseThrow(() -> new RuntimeException("Asset not found with id: " + id));
	}

	
	public Asset updateAsset(Long id , Asset asset)
	{
		Asset old=getAssetById(id);
		if(old==null) {
			return null;
		}
		if(asset.getName()!= null)
		{
			old.setName(asset.getName());
		}
		if(asset.getType()!= null)
		{
			old.setType(asset.getType());
		}
	
		if(asset.getStatus()!= null)
		{
			old.setStatus(asset.getStatus());
		}
		return repo.save(old);
		
	}
	
	public String softDeleteAsset(Long Id)
	{
		Asset asset = getAssetById(Id);
		if(asset==null)return "Asset not found";
		asset.setDeleted(true);
		repo.save(asset);
		return "Asset soft deleted";
	}
	
}

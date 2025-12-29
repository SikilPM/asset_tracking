package com.asset.assettracking;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/assets")
public class AssetController {
	
	@Autowired
	private AssetService service;
	
	
	@PostMapping
	public Asset create(@RequestBody Asset asset)
	{
		 return service.createAsset(asset);
	}
	
	@GetMapping
	public List<Asset> getAll()
	{
		 return service.getAllAsset();
	}
	
	@GetMapping ("/{id}")
	public Asset getById(@PathVariable Long id)
	{
     return service.getAssetById(id);

	}
	
	@PatchMapping  ("/{id}")
	public Asset updateAsset(@PathVariable Long id , @RequestBody Asset asset)
	{
		 return service.updateAsset(id,asset);
	}
	
	@DeleteMapping  ("/{id}")
	public String deleteAsset(@PathVariable Long id )
	{
		 return service.softDeleteAsset(id);
	}

	
	
}

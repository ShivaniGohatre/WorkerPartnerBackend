package com.workerpartner.profiledashboard.address.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.workerpartner.core.utilities.ProcessUtility;
import com.workerpartner.profiledashboard.address.entity.AddressEntity;
import com.workerpartner.profiledashboard.address.service.AddressService;

@RestController
@RequestMapping("/api/")
public class AddressController {

	public AddressService addressService;
	
	
	AddressController(AddressService addressService)
	{
		this.addressService = addressService;
	}
	
	
	@GetMapping("get/allActiveAddresses")
	public List<AddressEntity> getAllActiveAddress(Authentication auth)
	{
		Long customerId = (Long)auth.getPrincipal();
		
		
		 List<AddressEntity> allAddress =  addressService.getAllActiveAddress(customerId);
		 
		 return allAddress;
		
	}
	
	@PostMapping("/insert/newAddress")
	public void addNewAddress(Authentication auth, @RequestBody AddressEntity addressEntity)
	{
		Long custId = (Long)auth.getPrincipal();
		String refType = null ;
		
		boolean isEmployee = ProcessUtility.isEmployee(auth);
		if(!isEmployee)
		{
			refType = "CUST";
		}
		else {
			refType = "EMP";
		}
		
		addressEntity.setReferencetype(refType);
		
		addressService.addNewAddress(custId, addressEntity);
		
		
	}
	
	@PutMapping("/update/allActiveAddress")
	public void updateAddress(Authentication auth, @RequestBody AddressEntity addressEntity)
	{
		Long custId = (Long)auth.getPrincipal();
		addressService.updateAddress(custId, addressEntity);
		
	}
	
	@DeleteMapping("/delete/allActiveAddress")
	public void deleteAddress(Authentication auth,  @RequestParam(name="id")Long addressid)
	{
		Long custId = (Long)auth.getPrincipal();
		addressService.deleteAddress(custId, addressid);
		
	}
	
	
}

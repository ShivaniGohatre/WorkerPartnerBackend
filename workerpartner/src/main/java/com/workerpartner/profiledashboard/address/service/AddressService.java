package com.workerpartner.profiledashboard.address.service;

import java.util.List;

import com.workerpartner.profiledashboard.address.entity.AddressEntity;

public interface AddressService {

	
	public List<AddressEntity> getAllActiveAddress(Long custId) ;
	public void addNewAddress(Long custId, AddressEntity addressEntity);
	public void updateAddress(Long custId, AddressEntity addressEntity);
	public void deleteAddress(Long custId,Long addressid);
	
}

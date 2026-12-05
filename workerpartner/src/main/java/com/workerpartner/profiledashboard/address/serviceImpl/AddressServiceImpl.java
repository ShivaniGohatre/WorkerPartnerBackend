package com.workerpartner.profiledashboard.address.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.workerpartner.profiledashboard.address.entity.AddressEntity;
import com.workerpartner.profiledashboard.address.repository.AddressRepository;
import com.workerpartner.profiledashboard.address.service.AddressService;

import jakarta.transaction.Transactional;

@Service
public class AddressServiceImpl implements AddressService {

	 AddressRepository addressRepo;
	
	AddressServiceImpl(AddressRepository addressRepo)
	{
		this.addressRepo = addressRepo;
	}
	
	
	@Override
	public List<AddressEntity> getAllActiveAddress(Long custId) {
		
		List<AddressEntity> allAddressData = addressRepo.findAddressByCustId(custId);
		
		if(allAddressData != null && !allAddressData.isEmpty())
		{
			return allAddressData;
		}
		
		
		return null;
	}


	@Override
	public void addNewAddress(Long custId, AddressEntity addressEntity) {
        
		if(addressEntity != null)
		{
			addressEntity.setReferenceid(custId);
			addressEntity.setLang(Double.valueOf(0));
			addressEntity.setLat(Double.valueOf(0));
			
			addressRepo.save(addressEntity);

		}
		
	}


	@Override
	@Transactional
	public void updateAddress(Long custId, AddressEntity addressEntity) {

		if(addressEntity != null)
		{
			AddressEntity addressFromDb = addressRepo.findAddressByAddressId(addressEntity.getId(), custId );
		
		System.out.println("Fetched addressFromDb: " + addressFromDb);
		System.out.println("Incoming addressEntity: " + addressEntity);
		addressFromDb.setLabel(addressEntity.getLabel());
		addressFromDb.setLine1(addressEntity.getLine1());
		addressFromDb.setCity(addressEntity.getCity());
		addressFromDb.setState(addressEntity.getState());
		addressFromDb.setPincode(addressEntity.getPincode());
		addressFromDb.setLat(Double.valueOf(0));
		addressFromDb.setLang(Double.valueOf(0));
		//addressFromDb.setReferenceid(addressEntity.getReferenceid());
		//addressFromDb.setReferencetype(addressEntity.getReferencetype());

		}
	}


	
	@Override
	@Transactional
	public void deleteAddress(Long custId, Long addressid) {
		
		addressRepo.deleteAddressByAddressId(addressid, custId);
		
		
		
		
	}
	
	

}

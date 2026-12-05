package com.workerpartner.profiledashboard.address.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;
import org.springframework.data.repository.query.Param;

import com.workerpartner.profiledashboard.address.entity.AddressEntity;
import com.workerpartner.servicecategory.entity.ServiceCategory;

public interface AddressRepository extends JpaRepository<AddressEntity, Long> {

	
	@Query( value = "SELECT * FROM ADDRESS_DETAILS WHERE REFERENCEID = :custId", nativeQuery = true)
	  public List<AddressEntity> findAddressByCustId(@Param("custId") Long custId);
	    
	@Query( value = "SELECT * FROM ADDRESS_DETAILS WHERE ID = :id AND REFERENCEID = :custId ", nativeQuery = true)
	  public AddressEntity findAddressByAddressId(@Param("id") Long id, @Param("custId") Long custId );
	
	@Modifying
	@Query( value = "DELETE FROM ADDRESS_DETAILS WHERE ID = :id AND REFERENCEID = :custId ", nativeQuery = true)
	  public void deleteAddressByAddressId(@Param("id") Long id, @Param("custId") Long custId );
}

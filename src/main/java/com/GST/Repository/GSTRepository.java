package com.GST.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.GST.Entity.GSTEntity;


public interface GSTRepository extends JpaRepository<GSTEntity,Integer> {
	
 @Query(value = "SELECT percentage FROM gsttable WHERE hsn_code = ?1",nativeQuery = true)
	Integer getGstPercentage(Integer a);	

}

   
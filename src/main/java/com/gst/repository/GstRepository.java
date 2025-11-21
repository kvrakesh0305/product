package com.gst.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.gst.entity.Gst;

public interface GstRepository extends JpaRepository<Gst,Integer> {
	
	@Query(value="SELECT tax_percentage from gst.gst_details where hsncode = ?1",nativeQuery=true)
	 Integer getTax(Integer a);

}

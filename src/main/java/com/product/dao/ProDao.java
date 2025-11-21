package com.product.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.product.entity.Product;
import com.product.repository.ProRepository;



@Repository
public class ProDao {
	@Autowired
	ProRepository er;
	
	
	
	public String postData1(List<Product> a) {
		er.saveAll(a);
		return "saved";
		
		
	}
	
	public List<Product> getData1() {
		List<Product> a =er.findAll();
		return a;
	}

}

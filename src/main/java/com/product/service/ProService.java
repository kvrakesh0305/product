package com.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.dao.ProDao;
import com.product.entity.Product;

@Service
public class ProService {
	@Autowired
	ProDao ed;
	
	
	public String postData1(List<Product> a) {
		return ed.postData1(a);
	}

	public List<Product> getData1() {
		return ed.getData1();
	}
}

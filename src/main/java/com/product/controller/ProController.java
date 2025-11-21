package com.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.product.entity.Product;
import com.product.service.ProService;



@RestController
public class ProController {
	@Autowired
	ProService es;
	
	
	@PostMapping(value="PostData1")
	public String postData1(@RequestBody List<Product> a) {
		return es.postData1(a);
	}
	
	
	@GetMapping(value="GetData1")
	public List<Product> getData1() {
		return es.getData1();
	}
	

}

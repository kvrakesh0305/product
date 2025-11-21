package com.useproduct.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


@RestController

public class UProController {
	
		@Autowired
		RestTemplate rt;
		
		@GetMapping(value="/getAllProd")
		public List<PojoProduct> getAllProd(){
			String url1="http://localhost:8082/GetData1 ";
			String url2="http://localhost:8083/GetTax/ ";
			List<PojoProduct> x =rt.exchange(url1,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoProduct>>() {}).getBody();
			x.forEach(a->{
				Integer b =rt.exchange(url2+a.getHsncode(),HttpMethod.GET,null,Integer.class).getBody();
				a.setPrice(a.getPrice()+a.getPrice()*b/100);
			});
			return x;
			
			
		}

		

}

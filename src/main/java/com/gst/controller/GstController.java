package com.gst.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gst.entity.Gst;
import com.gst.service.GstService;





@RestController
public class GstController {
	@Autowired
	GstService es;
	
	
	@PostMapping(value="PostData1")
	public String postData1(@RequestBody List<Gst> a) {
		return es.postData1(a);
	}
	
	
	@GetMapping(value="GetData1")
	public List<Gst> getData1() {
		return es.getData1();
	}
	
	
	@GetMapping(value="GetTax/{a}")
	public Integer getTax(@PathVariable Integer a) {
		return es.getTax(a);
	}
	

}


package com.gst.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.gst.entity.Gst;
import com.gst.repository.GstRepository;




@Repository
public class GstDao {
	@Autowired
	GstRepository er;
	
	
	
	public String postData1(List<Gst> a) {
		er.saveAll(a);
		return "saved";
		
		
		
	}
	
	public List<Gst> getData1() {
		List<Gst> a =er.findAll();
		return a;
	}
	
	public Integer getTax(Integer a) {
		return er.getTax(a);
	}

}

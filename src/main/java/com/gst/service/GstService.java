package com.gst.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gst.dao.GstDao;
import com.gst.entity.Gst;


@Service
public class GstService {
	
	@Autowired
	GstDao ed;
	
	
	public String postData1(List<Gst> a) {
		return ed.postData1(a);
	}

	public List<Gst> getData1() {
		return ed.getData1();
	}
	
	public Integer getTax(Integer a) {
		return ed.getTax(a);
		
	}
}

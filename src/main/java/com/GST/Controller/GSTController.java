package com.GST.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GST.Entity.GSTEntity;
import com.GST.Service.GSTService;


@RestController
@RequestMapping(value="/Gst/api")

public class GSTController {

		 @Autowired
		 GSTService gs;
		
		 //SaveAll()
		 @PostMapping(value="/postValue")	
		 public String Postvalue(@RequestBody List<GSTEntity> e) {
			 return gs.Postvalue(e);
		 }
		 
		  @GetMapping(value="/hsnCode/{a}")
		    public Integer getGstPercentage(@PathVariable Integer a) {
		        return gs.getGstPercentage(a);
		      
		}}
		  
		   


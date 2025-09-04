package com.GST.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import com.GST.Entity.GSTEntity;
import com.GST.Repository.GSTRepository;

@Repository
public class GSTDao {
	@Autowired
	GSTRepository gr;
	
	//SaveAll()
	public String Postvalue(@RequestBody List<GSTEntity>e) {
	 gr.saveAll(e);
	 return "GST Saved Successfully";
	}

	public Integer getGstPercentage(Integer a) {
        return gr. getGstPercentage(a);
	}
	}

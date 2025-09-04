package com.GST.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.GST.Dao.GSTDao;
import com.GST.Entity.GSTEntity;

@Service
public class GSTService {

		@Autowired
		GSTDao gd;
		
		//SaveAll()
		public String Postvalue(@RequestBody List<GSTEntity>e) {
			return gd.Postvalue(e);
		}
		public Integer getGstPercentage(Integer a) {
	        return gd.getGstPercentage(a);
		}
		 

}

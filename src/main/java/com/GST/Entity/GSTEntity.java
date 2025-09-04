package com.GST.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity        //Stores object in database
@Table(name="gsttable")
public class GSTEntity {
	@Id         // it will the provide the id by default & one by one
	@GeneratedValue(strategy=GenerationType.IDENTITY)  

	private int id;
	private int hsnCode;
	private int percentage;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int gethsnCode() { 
		return hsnCode;
	}
	public void sethsnCode(int hsnCode) {
		this.hsnCode = hsnCode;
	}
	public int getPercentage() {
		return percentage;
	}
	public void setPercentage(int percentage) {
		this.percentage = percentage;
	}
                
}

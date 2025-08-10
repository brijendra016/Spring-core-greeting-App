package com.model;

import org.springframework.stereotype.Component;

@Component
public class Address {
	
	private String DoorNo;
	private String Locality;
	private String city;
	public String getDoorNo() {
		return DoorNo;
	}
	public void setDoorNo(String doorNo) {
		DoorNo = doorNo;
	}
	public String getLocality() {
		return Locality;
	}
	public void setLocality(String locality) {
		Locality = locality;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	
	}
	@Override
	public String toString() {
		return "Address [DoorNo=" + DoorNo + ", Locality=" + Locality + ", city=" + city + "]";
	}
	
	
	

}

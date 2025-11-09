package com.example;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;

import org.hibernate.annotations.UpdateTimestamp;

@Entity
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="STREET")
	private String street;
	@Column(name="City",length = 100)
	private String city;
	
	private double x;
	private boolean isfalse;
	@UpdateTimestamp
	private Date addingdate;
	public Address(int id, String street, String city, double x, boolean isfalse) {
		super();
		this.id = id;
		this.street = street;
		this.city = city;
		this.x = x;
		this.isfalse = isfalse;
	}
	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public double getX() {
		return x;
	}
	public void setX(double x) {
		this.x = x;
	}
	public boolean isIsfalse() {
		return isfalse;
	}
	public void setIsfalse(boolean isfalse) {
		this.isfalse = isfalse;
	}
	@Override
	public String toString() {
		return "Address [id=" + id + ", street=" + street + ", city=" + city + ", x=" + x + ", isfalse=" + isfalse
				+ "]";
	}
	

}

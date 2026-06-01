package com.entity;

public class Product {
	private int id;
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	private String name;
	private float price;
	private float quantity;
	private float total_price;
	
	public void setname(String name) {
		this.name = name;
	}
	
	public String getname() {
		return name;
	}
	
	public void setprice(float price) {
		this.price = price;
	}
	
	public float getprice() {
		return price;
	}
	
	public void setquantity(float quantity) {
		this.quantity = quantity;
	}
	
	public float getquantity() {
		return quantity;
	}
	
	public void settotal_price(float total_price) {
		this.total_price = total_price;
	}
	
	public float gettotal_price() {
		return total_price;
	}
}

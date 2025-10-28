package com.example.vehicle;
import org.springframework.stereotype.Component;

@Component
public class Tyre {
	
	private String brand;
	private int size;
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getSize() {
		return size;
	}
	public void setSize(int size) {
		this.size = size;
	}
	
	public void showTyreDetails() {
		System.out.println("Tyre Details: Brand = " + brand + ", Size = " + size);
	}

}

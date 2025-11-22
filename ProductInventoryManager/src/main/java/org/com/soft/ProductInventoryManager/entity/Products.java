package org.com.soft.ProductInventoryManager.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Products {
	@Id
	private int id;
	private String name;
	private double price;
	private int quality;
	private String manufacturer;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuality() {
		return quality;
	}
	public void setQuality(int quality) {
		this.quality = quality;
	}
	public String getManufacturer() {
		return manufacturer;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	@Override
	public String toString() {
		return "Products [id=" + id + ", name=" + name + ", price=" + price + ", quality=" + quality + ", manufacturer="
				+ manufacturer + "]";
	}

}

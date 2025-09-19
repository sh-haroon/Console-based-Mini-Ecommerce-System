package com.ecommerceSystem;

public class Electronics extends Product {
	private int warrantyPeriod;
	private String brand;

	public Electronics(String name, String description, double price, int warrantyPeriod, String brand) {
		super(name, description, price);
		this.warrantyPeriod = warrantyPeriod;
		this.brand = brand;

	}

	public void calculateDiscount() {
		System.out.println("Electronic products :");
		if (this.getPrice() > 10000) {
			this.setPrice(this.getPrice() - (this.getPrice() * 0.15));
			System.out.println("Discounted Price on more than 10000 price Electronics : " + this.getPrice());
		} else {
			this.setPrice(this.getPrice() - (this.getPrice() * 0.05));
			System.out.println("Discounted Price on electronics : " + this.getPrice());
		}
	}

	public void displayInfo() {
		System.out.println("Name of Prodcut : " + this.getName());
		System.out.println("Description : " + this.getDescription());
		System.out.println("Price : " + this.getPrice());
		System.out.println("Brand : " + this.brand);
		System.out.println("Warranty Perion [months/year] : " + this.warrantyPeriod);
	}
}

package com.ecommerceSystem;

public class Clothing extends Product {

	private String size;
	private String color;
	private String material;

	public Clothing(String name, String description, double price, String size, String color, String material) {
		super(name, description, price);
		this.size = size;
		this.color = color;
		this.material = material;
	}

	public void calculateDiscount() {
		System.out.println("Clothing :");
		if (this.getPrice() > 2000 && this.material.equalsIgnoreCase("Cotton")) {
			this.setPrice(this.getPrice() - (this.getPrice() * 0.25));
			System.out.println("Discounted Price on more than 2000 price Electronics : " + this.getPrice());
		} else if (this.material.equalsIgnoreCase("Cotton")) {
			this.setPrice(this.getPrice() - (this.getPrice() * 0.20));
			System.out.println("Discounted Price on cotton clothing : " + this.getPrice());
		} else if (this.getPrice() > 2000) {
			this.setPrice(this.getPrice() - (this.getPrice() * 0.25));
			System.out.println("Discounted Price on more than 2000 price Electronics : " + this.getPrice());
		} else {
			this.setPrice(this.getPrice() - (this.getPrice() * 0.10));
			System.out.println("Discounted Price on all type of clothing : " + this.getPrice());
		}

	}

	public void displayInfo() {
		System.out.println("Name of Prodcut : " + this.getName());
		System.out.println("Description : " + this.getDescription());
		System.out.println("Price : " + getPrice());
		System.out.println("Size [L/M/S] : " + this.size);
		System.out.println("Color : " + this.color);
	}
}

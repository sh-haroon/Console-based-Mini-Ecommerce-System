package com.ecommerceSystem;

public class Product {
	private String name;
	private String description;
	private double price;

	public Product(String name, String description, double price) {
		this.setName(name);
		this.setDescription(description);
		this.price = price;
	}

	public void calculateDiscount() {
		System.out.println("This is generic 10% off on all products :");
		this.price = this.price - (this.price * 0.10);
		System.out.println("Discounted Price : " + this.price);
	}

	public void displayProductInfo() {
		System.out.println("Name of Prodcut : " + this.getName());
		System.out.println("Description : " + this.getDescription());
		System.out.println("Price : " + this.price);
		System.out.println("generic Discount price : " + (this.price - (this.price * 0.10)));
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public static void main(String[] args) {

		Product item1 = new Product("fan", " a high quality product ", 5000);

		System.out.println(" Product class testing");
		System.out.println("===============================================================");
		item1.displayProductInfo();

		System.out.println("------------------------------------");
		item1.calculateDiscount();
		System.out.println("After Discount");
		item1.displayProductInfo();

		System.out.println("-----------------------------------------------------------");

		System.out.println(" Electronics class testing");

		System.out.println("===============================================================");

		Electronics electronic1 = new Electronics("laptop", "intel core i7", 90000, 12, "HP");
		Electronics electronic2 = new Electronics("headset", "good quality ", 5000, 6, "v");

		System.out.println("------------------------------------");
		electronic1.calculateDiscount();
		System.out.println("After Discount");
		electronic1.displayProductInfo();

		System.out.println("------------------------------------");
		electronic2.calculateDiscount();
		System.out.println("After Discount");
		electronic2.displayProductInfo();
		System.out.println("===============================================================");

		Clothing cloth1 = new Clothing("t-shirt", "soft fabric", 500, "M", "Blue", "cotton");
		Clothing cloth2 = new Clothing("shirt", "soft fabric", 2500, "L", "red", "lenin");
		Clothing cloth3 = new Clothing("dress", "soft fabric", 3500, "M", "Black", "cotton");
		Clothing cloth4 = new Clothing("pant", "soft fabric", 400, "L", "Blue", "bbb");

		System.out.println(" clothing class testing");

		System.out.println("------------------------------------");
		cloth1.calculateDiscount();
		System.out.println("After Discount");
		cloth1.displayProductInfo();

		System.out.println("------------------------------------");
		cloth2.calculateDiscount();
		System.out.println("After Discount");
		cloth2.displayProductInfo();

		System.out.println("------------------------------------");
		cloth3.calculateDiscount();
		System.out.println("After Discount");
		cloth3.displayProductInfo();

		System.out.println("------------------------------------");
		cloth4.calculateDiscount();
		System.out.println("After Discount");
		cloth4.displayProductInfo();

	}
}

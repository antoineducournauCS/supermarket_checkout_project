package com.supermarket.model;

import java.util.Objects;

public class Item {
	private String name;
	private Category category;
	private double unitPrice;
	private double weight;
	
	public Item(String name, Category category, double unitPrice, double weight) {
		this.name = name;
		this.category = category;
		this.unitPrice = unitPrice;
		this.weight = weight;
	}

	public String getName() {return name;}
	public Category getCategory() {return category;}
	public double getUnitPrice() {return unitPrice;}
	public double getWeight() {return weight;}

	@Override
	public int hashCode() {
		return Objects.hash(name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Item other = (Item) obj;
		return Objects.equals(name, other.name);
	}
	
	
}


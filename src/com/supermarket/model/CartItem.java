package com.supermarket.model;

public class CartItem {
	private Item item;
	private int quantity;
	
	public CartItem(Item item, int quantity) {
		this.item = item;
		this.quantity = quantity;
	}
	
	public Item getItem() { return item;}
	public int getQuantity() { return quantity;}
	
	public void changeQuantity(int newQuantity) {
		this.quantity = newQuantity;
	}
}

package com.supermarket.model;

import java.util.ArrayList;

public class Cart {
	private ArrayList<CartItem> items = new ArrayList<>();
	
	public ArrayList<CartItem> getItems() { return items;}
	
	public void addItem(Item item, int quantity) {
		CartItem newItem = new CartItem(item, quantity);
		items.add(newItem);
	}
	
	
	public void removeItem(Item item) {
		boolean changed = false;
		boolean remove = false;
		CartItem itemToRemove=null;
		for(CartItem cartItem : items) {
			if(cartItem.getItem()==item) {
				remove = true;
				itemToRemove = cartItem;
				changed = true;
				break;
			}
		}
		if(remove) {items.remove(itemToRemove);}
		if(changed == false) {
			System.out.println("Impossible d'enlever l'élément du panier");
		}
	}
	
	public void updateQuantity(Item item, int quantity) {
		boolean changed = false;
		if(quantity==0) {
			this.removeItem(item);
			changed = true;
		}
		for(CartItem cartItem : items) {
			if(cartItem.getItem()==item) {
				cartItem.changeQuantity(quantity);
				changed = true;
				break;
			}
		}
		if(changed == false) {
			System.out.println("L'article n'a pas été trouvé");
		}
	}
	
	public void clear() {
		this.items.clear();
	}
	
	public boolean isEmpty() {
		if(this.items.size()==0) {
			return true;
		}
		return false;
	}
	
	public double getTotalWeight() {
		double total = 0;
		for(CartItem cartItem : items) {
			total = total + cartItem.getItem().getWeight()*cartItem.getQuantity();
		}
		return total;
	}
	
	public double getRawTotal() {
		double total = 0;
		for(CartItem cartItem : items) {
			total = total + cartItem.getItem().getUnitPrice()*cartItem.getQuantity();
		}
		return total;
	}
}



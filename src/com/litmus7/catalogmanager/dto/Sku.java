package com.litmus7.catalogmanager.dto;

import java.util.Map;

public class Sku {
	private int skuId;
	private int productId;
	private Map<String, String> attributes;
	private double price;
	private int quantity;
	
	public Sku(int skuId, int productId, Map<String, String> attributes, double price, int quantity) {
		super();
		this.skuId = skuId;
		this.productId = productId;
		this.attributes = attributes;
		this.price = price;
		this.quantity = quantity;
	}
	public int getSkuId() {
		return skuId;
	}
	public void setSkuId(int skuId) {
		this.skuId = skuId;
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public Map<String, String> getAttributes() {
		return attributes;
	}
	public void setAttributes(Map<String, String> attributes) {
		this.attributes = attributes;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "Sku [skuId=" + skuId + ", productId=" + productId + ", attributes=" + attributes + ", price=" + price
				+ ", quantity=" + quantity + "]";
	}
	
	
	
}

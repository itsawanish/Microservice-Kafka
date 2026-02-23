package com.producer.order.dto;

public class OrderRequest {
	
	
	private String itemName;
	private String itemDescrip;
	private String quanty;
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getItemDescrip() {
		return itemDescrip;
	}
	public void setItemDescrip(String itemDescrip) {
		this.itemDescrip = itemDescrip;
	}
	public String getQuanty() {
		return quanty;
	}
	public void setQuanty(String quanty) {
		this.quanty = quanty;
	}
	
	
	

}

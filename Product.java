package oop;

import java.math.BigDecimal;
class Product{
	String code;
	String item;
	String type;
	String karat;
	BigDecimal count;
	BigDecimal weight;
	BigDecimal labor;
	 BigDecimal priceSell;
         BigDecimal priceBuy;
         String company;
	Product(){}
        
	Product(String Code, String Item, 
	String type, String Karat, BigDecimal count, 
	BigDecimal Weight, BigDecimal labor,
        BigDecimal priceSell,BigDecimal priceBuy,String company){
	this.code=Code;
	this.item=Item;
	this.type=type;
	this.karat=karat;
	this.count=count;
	this.weight=Weight;
	this.labor=labor;
        this.priceSell= priceSell;
        this.priceBuy=priceBuy;
        this.company=company;
		} 
	}
	
	


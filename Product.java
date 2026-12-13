package oop;

import java.math.BigDecimal;
class Product implements Price{
	String code;
	String item;
	String type;
	String karat;
	BigDecimal count;
	BigDecimal weight;
	BigDecimal labor;
	 private BigDecimal priceSell;
         private BigDecimal priceBuy;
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
        public BigDecimal getPriceSell(){
        return priceSell;
        }
        public BigDecimal getPriceBuy(){
        return priceBuy;
        }
        public void setPriceSell(BigDecimal priceSell){
        this.priceSell=priceSell;
        }
        public void setPriceBuy(BigDecimal priceBuy){
        this.priceBuy=priceBuy;
        }
	}
	
	


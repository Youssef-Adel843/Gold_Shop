package org.example.shop_job2;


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
	String type, String karat, BigDecimal count,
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
		public String getCode() {return code;}
		public String getItem() {return item;}
		public String getKarat() {return karat;}
		public String getType() {return type;}
		public BigDecimal getCount() {return count;}
		public BigDecimal getLabor() {return labor;}
		public BigDecimal getWeight() {return weight;}
		public String getCompany() {return company;}
	    public void setPriceSell(BigDecimal priceSell){
		this.priceSell=priceSell;
	}
	    public void setPriceBuy(BigDecimal priceBuy){
		this.priceBuy=priceBuy;
	}
		public void setCode(String code) {this.code = code;}
		public void setCompany(String company) {this.company = company;}
		public void setCount(BigDecimal count) {this.count = count;}
		public void setItem(String item) {this.item = item;}
		public void setKarat(String karat) {this.karat = karat;}
		public void setLabor(BigDecimal labor) {this.labor = labor;}
		public void setType(String type) {this.type = type;}
		public void setWeight(BigDecimal weight) {this.weight = weight;}

}
	
	


package oop;

import java.math.BigDecimal;

public class DynamicProduct extends Product{
	DynamicProduct(){}
        public String getCompany(){return  company;}
        public BigDecimal getLabor(){return labor;}
        public void setCompany(String company){this.company=null;}
        public void setLabor(BigDecimal labor){this.labor=new BigDecimal("1");}
	DynamicProduct(String code, String item, 
	String type, String Karat, BigDecimal count, 
	BigDecimal Weight, BigDecimal labor,
        BigDecimal priceSell,BigDecimal priceBuy,String company) {
		super(code,item,type,Karat,count,Weight,new BigDecimal("1"), priceSell,priceBuy,null);
		} 
	}
	
package org.example.shop_job2;


import java.math.BigDecimal;
class StaticProduct extends Product{
        StaticProduct(){}
	StaticProduct(String code, String item, 
	String type, String Karat, BigDecimal count, 
	BigDecimal Weight, BigDecimal labor,
        BigDecimal priceSell,BigDecimal priceBuy,String company){
		super(code,item,type,Karat,count,Weight,labor, priceSell,priceBuy,company);
		
		}  
	}

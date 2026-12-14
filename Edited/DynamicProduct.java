package org.example.shop_job2;


import java.math.BigDecimal;

public class DynamicProduct extends Product{
	DynamicProduct(){}
	DynamicProduct(String code, String item, 
	String type, String Karat, BigDecimal count, 
	BigDecimal Weight, BigDecimal labor,
        BigDecimal priceSell,BigDecimal priceBuy,String company) {
		super(code,item,type,Karat,count,Weight,new BigDecimal("1"), priceSell,priceBuy,null);
		} 
	}
	
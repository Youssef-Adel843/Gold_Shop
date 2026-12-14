package oop;

import java.math.BigDecimal;
class StaticProduct extends Product{
    void hello(){}
        StaticProduct(){}
	StaticProduct(String code, String item, 
	String type, String Karat, BigDecimal count, 
	BigDecimal Weight, BigDecimal labor,
        BigDecimal priceSell,BigDecimal priceBuy,String company){
		super(code,item,type,Karat,count,Weight,labor, priceSell,priceBuy,company);
		
		}  
        public String getCompany(){return  company;}
        public BigDecimal getLabor(){return labor;}
        public void setCompany(String company){this.company=company;}
        public void setLabor(BigDecimal labor){this.labor=labor;}
	}

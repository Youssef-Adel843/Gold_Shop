/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication38;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class SaleItem {
    private String SerialNumber ; 
    private String ProductType;
    private int Karat;
    private BigDecimal gty;
    private BigDecimal wight;
    private BigDecimal PricePerGram;
    private BigDecimal laborCost ;
    public SaleItem(String  SerialNumber , String ProductType , int Karat ,BigDecimal gty ,BigDecimal  wight ,BigDecimal PricePerGram ,  BigDecimal laborCost ){
        this.SerialNumber =  SerialNumber  ;
        this.ProductType = ProductType;
        this.Karat = Karat;
        this.gty=gty;
        this.wight = wight; 
        this.PricePerGram =PricePerGram;
        this.laborCost = laborCost;
    }
    public String getSerialNumber (){
        return SerialNumber;
    }
    public String getProductType(){
        return ProductType;
    }
    public int getKarat(){
        return Karat;
    }
    public BigDecimal getwight(){
        return  wight;
    }
    public BigDecimal getPricePerGram (){
        return PricePerGram;
    }
    public BigDecimal getlaborCost (){
        return laborCost;
    }
    public BigDecimal CalculateGoldPrice(){
        //نحسب سعر الذهب بنضرب وزنه في سعر الجرام
        return wight.multiply(PricePerGram).setScale(2, RoundingMode.HALF_UP);
    }
    public BigDecimal CalculatFinalItemPrice(){
        // نحسب سعر القطعة مع المصنعية بتاعتها
        return CalculateGoldPrice().add(laborCost);
    }
    @Override
    public String toString(){
        return "SN : " + SerialNumber + " | " + "PT : "+ProductType + " | " + " Kt : "+Karat +" | " + "Wg : " + wight + " | " + "Item Price : "+ CalculatFinalItemPrice();
    }
}

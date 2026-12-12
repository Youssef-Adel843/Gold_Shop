/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication38;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class Sale {
  private int SaleID;
  private String invoiceID;
  private LocalDateTime saleDate;
  private String customerName ;
  private String customerPhone;
  private BigDecimal discount = BigDecimal.ZERO;
  private BigDecimal totalBeforeDiscount = BigDecimal.ZERO;
  private BigDecimal Tax;
  public Sale(int SaleID, String invoiceID ,LocalDateTime saleDate, String customerName , String customerPhone , BigDecimal Tax ){
    this.SaleID = SaleID;
    this.invoiceID= invoiceID;
    this.saleDate= saleDate;
    this.customerName = customerName;
    this.customerPhone = customerPhone;
    this.Tax= Tax ; 
}
  public int getSaleID(){
      return SaleID;
  }
 public String getInvoiceID(){
    return invoiceID; 
 }
 public LocalDateTime getSaleDate(){
     return saleDate;
 }
 public void setCustomerName(String name){
     this.customerName = name;
 }
 public void setCustomerPhone(String PhoneNo){
     this.customerPhone=PhoneNo;
 }
 private Payment payment;
 public void setPayment(Payment payment){
     // تستقبل الدفع و تخزنه عندها
     this.payment= payment;
 }
 public Payment getPayment() {
     // ترجع ال  payment عشان تستدعي طرق الدفع او الDetails بتاعت الدفع
     return payment;
 }
  public void setTotalBeforeDiscount(BigDecimal totalBeforeDiscount){
     this.totalBeforeDiscount = totalBeforeDiscount;
 }
 public void setDiscount(BigDecimal discount){
     this.discount = discount ; 
 }
 public  BigDecimal getAmountAfterDiscount(){
     return totalBeforeDiscount.subtract(discount);
 }
 public BigDecimal getTaxAmount(){
     return getAmountAfterDiscount().multiply(Tax).setScale(2, RoundingMode.HALF_UP);
 }
 public BigDecimal getTotalToPay(){
    return getAmountAfterDiscount().add(getTaxAmount());
}
        
 
}

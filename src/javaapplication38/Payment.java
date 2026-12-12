/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication38;
import java.time.LocalDateTime;
import java.math.BigDecimal;
public abstract class Payment {
    private String paymentType;
    private BigDecimal totalAmount;
    private LocalDateTime paymentDate;
    
    public Payment(String paymentType , BigDecimal totalAmount){
        this.paymentType=paymentType ;
        this.totalAmount=totalAmount;
        this.paymentDate= LocalDateTime.now();
    }
    public String getPaymentType(){
        return paymentType;
    }
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    public LocalDateTime getpaymentDate(){
        return paymentDate;
    }
    protected boolean isAmountValid(){
        return totalAmount.compareTo(BigDecimal.ZERO) > 0 ;
    }
    public abstract BigDecimal calculateFee(BigDecimal amount);
    public BigDecimal  getTotal_Amount_With_Fee (){
        return (totalAmount.add(calculateFee(totalAmount)) );
    }
    
    public abstract boolean processPayment();
    public abstract String getPaymentDetails();
}   

        
   

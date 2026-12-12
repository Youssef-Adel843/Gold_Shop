/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication38;
import java.math.BigDecimal ;
public class CashPayment extends Payment {
    private BigDecimal AmountRecv;
    public CashPayment (BigDecimal totalAmount , BigDecimal AmountRecv){
        super("Cash",totalAmount);
        this.AmountRecv = AmountRecv ; 
    }

    @Override
    public BigDecimal calculateFee(BigDecimal amount) {
      return BigDecimal.ZERO;
    }

    @Override
    public boolean processPayment() {
       BigDecimal total = getTotal_Amount_With_Fee ();
       if (isAmountValid() && AmountRecv.compareTo(total)>= 0){
           if(AmountRecv.compareTo(total) == 0){
           System.out.println("Cash payment Accepted | No Remaining");
       }
           else{
               System.out.println("Cash payment Accepted | Remaining: "+ AmountRecv.subtract(total));
           } 
           return true;
       }
       else {
           System.out.println("Cash Payment Failed");
               return false;    }
    }

    @Override
    public String getPaymentDetails() {
     return "Received : "+AmountRecv +" | Fee : "+calculateFee(getTotalAmount());
    }
    
}

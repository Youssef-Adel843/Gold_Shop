/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication38;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class CardPayment extends Payment{
    private String cardLastFourDigits;
public CardPayment(String cardLastFourDigits , BigDecimal totalAmount ){
    super("Card", totalAmount);
    this.cardLastFourDigits = cardLastFourDigits;

}
    @Override
    public BigDecimal calculateFee(BigDecimal amount) {
        return amount.multiply(new BigDecimal("0.02")).setScale(2, RoundingMode.HALF_UP);
     //لو اخر رقم من الجهة العشرية بعد الخانتين اكبر من خمسة تقربه لفوق ولو اقل منها تقربه لتحت
    }

    @Override
    public boolean processPayment() {
      if (isAmountValid() && cardLastFourDigits !=null &&  cardLastFourDigits.length()==4 ){
          System.out.println("Card Payment Accepted | Total with Fee: "+ getTotal_Amount_With_Fee ()); 
          return true;
      }
      else {
          System.out.println("Card Payment Failed");
          return false;
      }
    }

    @Override
    public String getPaymentDetails() {
       return "Card ending : "+cardLastFourDigits +" | Fee : "+ calculateFee(getTotalAmount());
    }
}

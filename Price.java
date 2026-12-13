
package oop;
import java.math.BigDecimal;
public interface Price {
    BigDecimal getPriceSell();
    BigDecimal getPriceBuy();
    void setPriceSell(BigDecimal priceSell);
    void setPriceBuy(BigDecimal priceBuy);
}

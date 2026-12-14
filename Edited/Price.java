
package org.example.shop_job2;

import java.math.BigDecimal;
public interface Price {
    BigDecimal getPriceSell();
    BigDecimal getPriceBuy();
    void setPriceSell(BigDecimal priceSell);
    void setPriceBuy(BigDecimal priceBuy);
}

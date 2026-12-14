package org.example.shop_job2;

import java.math.BigDecimal;

public class SaleInput {
    public final BigDecimal quantity;
    public final BigDecimal labor;

    public SaleInput(BigDecimal quantity, BigDecimal labor) {
        this.quantity = quantity;
        this.labor = labor;
    }
}

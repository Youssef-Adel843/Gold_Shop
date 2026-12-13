package oop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.sql.DriverManager;

public class GoldSaleWorkflow {
    String url = "";
    String user = "root";
    String password = "1234"; 

    private static final Set<String> ALLOWED_TABLES = new HashSet<>(
            Arrays.asList("static_products", "dynamic_products")
    );

    public static class SaleInput {
        public final BigDecimal quantity;
        public final BigDecimal labor;

        public SaleInput(BigDecimal quantity, BigDecimal labor) {
            this.quantity = quantity;
            this.labor = labor;
        }
    }

    public static class FoundProduct {
        public final Product product;
        public final String table;

        public FoundProduct(Product product, String table) {
            this.product = product;
            this.table = table;
        }
    }

    public static String readAndValidateCode(Scanner scanner) {
        while (true) {
            System.out.print("أدخل كود المنتج: ");
            // trim:"    2   "=>"2"
            String code = scanner.nextLine().trim();
            if (!code.isEmpty()) {
                return code;
            }
            System.out.println("الكود لا يمكن أن يكون فارغاً.");
        }
    }
// throws used with erorr
    public static boolean isProductExistsInAnyTable(Connection con, String code) throws SQLException {
            String sql = "SELECT 1 FROM product WHERE code = ? LIMIT 1";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, code);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return true;
                    }
                }
            }
        
        return false;
    }

    public  FoundProduct getProductByCode(String code) {
    String sql = "SELECT * FROM product WHERE code = ? LIMIT 1";

    try (Connection con = DriverManager.getConnection(url, user, password);
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, code);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String item = rs.getString("item");
                String type = rs.getString("type");
                String karat = rs.getString("karat");
                BigDecimal count = rs.getBigDecimal("count");
                BigDecimal weight = rs.getBigDecimal("weight");
                BigDecimal labor = rs.getBigDecimal("labor");
                BigDecimal priceSell = rs.getBigDecimal("priceSell");
                BigDecimal priceBuy = rs.getBigDecimal("priceBuy");
                String company = rs.getString("company");

                Product product = (company == null)
                        ? new DynamicProduct(code, item, type, karat, count, weight, labor, priceSell, priceBuy, company)
                        : new StaticProduct(code, item, type, karat, count, weight, labor, priceSell, priceBuy, company);

                return new FoundProduct(product, "product");
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}

    public static SaleInput getQuantityAndLabor(Scanner scanner, Product product) {
        BigDecimal qty = BigDecimal.ONE;
        System.out.println("الكمية الافتراضية: " + qty);

        while (true) {
            System.out.print("أدخل الكمية: ");
            try {
                BigDecimal inputQty = new BigDecimal(scanner.nextLine().trim());
                if (inputQty.compareTo(BigDecimal.ZERO) > 0) {
                    qty = inputQty;
                    break;
                }
                System.out.println("الكمية يجب أن تكون أكبر من صفر.");
            } catch (NumberFormatException e) {
                System.out.println("إدخال غير منطقي.");
            }
        }

        if (product.company == null) {
            while (true) {
                System.out.print("أدخل المصنعية: ");
                try {
                    BigDecimal labor = new BigDecimal(scanner.nextLine().trim());
                    if (labor.compareTo(BigDecimal.ZERO) >= 0) {
                        return new SaleInput(qty, labor);
                    }
                    System.out.println("المصنعية لا يمكن أن تكون سالبة.");
                } catch (NumberFormatException e) {
                    System.out.println("إدخال غير منطقي.");
                }
            }
        }

        return new SaleInput(qty, null);
    }

    public static boolean isStockAvailable(Product product, BigDecimal requestedQty) {
        if (requestedQty == null || requestedQty.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("الكمية غير منطقية.");
            return false;
        }

        if (product.count == null || requestedQty.compareTo(product.count) > 0) {
            System.out.println("الكميه غير متاحه حاليا");
            return false;
        }

        return true;
    }

    public static BigDecimal calculateSaleAmount(Product product, BigDecimal soldQty, BigDecimal userLabor) {
        BigDecimal weight = (product.weight != null) ? product.weight : BigDecimal.ONE;
        BigDecimal priceSell = (product.priceSell != null) ? product.priceSell : BigDecimal.ZERO;

        BigDecimal goldValue = priceSell.multiply(weight).multiply(soldQty);

        BigDecimal laborPerUnit;
        if (product.company != null) {
            laborPerUnit = (product.labor != null) ? product.labor : BigDecimal.ZERO;
        } else {
            laborPerUnit = (userLabor != null) ? userLabor : BigDecimal.ZERO;
        }

        BigDecimal totalLabor = laborPerUnit.multiply(soldQty);
        return goldValue.add(totalLabor);
    }

    public  BigDecimal processSale(
        String table,
        Product product,
        BigDecimal soldQty,
        BigDecimal saleAmount,
        BigDecimal dailySalesTotal
) {
    BigDecimal remainingCount = product.count.subtract(soldQty);
    String sql = "UPDATE " + table + " SET count = ? WHERE code = ?";

    try (Connection con = DriverManager.getConnection(url, user, password)) {
        boolean previousAutoCommit = con.getAutoCommit();
        con.setAutoCommit(false);

        try {
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setBigDecimal(1, remainingCount);
                ps.setString(2, product.code);
                ps.executeUpdate();
            }

            con.commit();
            product.count = remainingCount;
            return dailySalesTotal.add(saleAmount);
        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                con.setAutoCommit(previousAutoCommit);
            } catch (SQLException autoCommitEx) {
                autoCommitEx.printStackTrace();
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return dailySalesTotal;
}

    public BigDecimal executeSale(Scanner scanner, BigDecimal dailySalesTotal) throws SQLException {
    String code = readAndValidateCode(scanner);

    try (Connection con = DriverManager.getConnection(url, user, password)) {
        if (!isProductExistsInAnyTable(con, code)) {
            System.out.println("المنتج غير موجود.");
            return dailySalesTotal;
        }
    } catch (SQLException e) {
        e.printStackTrace();
        return dailySalesTotal;
    }

    FoundProduct found = getProductByCode(code);
    if (found == null || found.product == null) {
        System.out.println("غير موجود");
        return dailySalesTotal;
    }

    Product product = found.product;
    SaleInput input = getQuantityAndLabor(scanner, product);

    if (!isStockAvailable(product, input.quantity)) {
        return dailySalesTotal;
    }

    BigDecimal saleAmount = calculateSaleAmount(product, input.quantity, input.labor);
    BigDecimal updatedDailyTotal = processSale(found.table, product, input.quantity, saleAmount, dailySalesTotal);
    SoldProduct.addToSold(code, input.quantity, saleAmount, product.company);

    System.out.println("تمت عملية البيع بنجاح.");
    System.out.println("قيمة البيعة: " + saleAmount.setScale(2, RoundingMode.HALF_UP));
    System.out.println("إجمالي مبيعات اليوم: " + updatedDailyTotal.setScale(2, RoundingMode.HALF_UP));

    return updatedDailyTotal;
}
}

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
    static String url = "";
    static String user = "";
    static String password = ""; 

    public static boolean isProductExists(Connection con, String code) throws SQLException {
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

    public  Product getProdctByCode(String code) {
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

                Product p=(company==null)?new DynamicProduct(code, item, type, karat, count, weight, labor, priceSell, priceBuy, company):
                        new StaticProduct(code, item, type, karat, count, weight, labor, priceSell, priceBuy, company);

                return p;
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
    


    public static SaleInput getQuantityAndLabor(Scanner scanner, Product product) {
        BigDecimal count ;
        while (true) {
            try {
                BigDecimal inputQty = new BigDecimal(scanner.nextLine().trim());
                if (inputQty.compareTo(BigDecimal.ZERO) > 0) {
                    count = inputQty;
                    break;
                }
                System.out.println("الكمية يجب أن تكون أكبر من صفر.");
            } catch (NumberFormatException e) {
                System.out.println("إدخال غير منطقي.");
            }
        }

        if (product.company == null) {
            while (true) {
                try {
                    BigDecimal labor = new BigDecimal(scanner.nextLine().trim());
                    if (labor.compareTo(BigDecimal.ZERO) >= 0) {
                        return new SaleInput(count, labor);
                    }
                    System.out.println("المصنعية لا يمكن أن تكون سالبة.");
                } catch (NumberFormatException e) {
                    System.out.println("إدخال غير منطقي.");
                }
            }
        }

        return new SaleInput(count, null);
    }

    public static boolean isStockAvailable(Product product, BigDecimal requestedQty) {
        if (requestedQty.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("الكمية غير منطقية.");
            return false;
        }

        if (requestedQty.compareTo(product.count) > 0) {
            System.out.println("الكميه غير متاحه حاليا");
            return false;
        }

        return true;
    }

    public static BigDecimal calculateSaleAmount(String code, BigDecimal soldQty, BigDecimal userLabor) {
        String sql="SELECT weight , labor , priceSell , company FROM product WHERE code = ?";
        try(Connection con = DriverManager.getConnection(url, user, password);
	    PreparedStatement pstmt = con.prepareStatement(sql);
	    ResultSet rs = pstmt.executeQuery()){
            BigDecimal w=null;
            BigDecimal l=null;
            BigDecimal ps = null;
            String c = null;
        if(rs.next()){
        w=rs.getBigDecimal("weight");
        l=rs.getBigDecimal("labor");
        ps=rs.getBigDecimal("priceSell");
        c=rs.getString("company");
        }
        BigDecimal goldValue = ps.multiply(w).multiply(soldQty);

        BigDecimal laborPerUnit;
        if (c != null) {
            laborPerUnit =l;
        } else {
            laborPerUnit = userLabor;
        }

        BigDecimal totalLabor = laborPerUnit.multiply(soldQty);
        return goldValue.add(totalLabor);
        }catch(Exception e){
            System.out.println("Error");
        }
        return null;
 
    }

    public  void SubCountFromDB(
        String code,
        BigDecimal soldQty
) {
    String sql="SELECT count FROM product WHERE code = ?";
    String sqlUpdate = "UPDATE product SET count = ? WHERE code = ?";

    try (Connection con = DriverManager.getConnection(url, user, password)) {
        boolean previousAutoCommit = con.getAutoCommit();
        con.setAutoCommit(false);
        BigDecimal count = null;
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,code);
            ResultSet rs=ps.executeQuery();
            count = rs.getBigDecimal("count");
        }catch (Exception e){System.out.println("Count isn't exist");}
        BigDecimal remainingCount = count.subtract(soldQty);
        try {
            try (PreparedStatement ps = con.prepareStatement(sqlUpdate)) {
                ps.setBigDecimal(1, remainingCount);
                ps.setString(2, code);
                ps.executeUpdate();
            }

            con.commit();
            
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

}

}
package org.example.shop_job2;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;


public class SoldProduct {
    String code;
    BigDecimal count;
    String karat;
    String type;
    BigDecimal totalprice;
    String company;
    LocalDateTime Time;
    static BigDecimal totalPriceOfSold = BigDecimal.ZERO;

    SoldProduct(String code, BigDecimal count, String karat, String type, BigDecimal totalprice, String company) {
        this.code = code;
        this.count = count;
        this.karat = karat;
        this.type = type;
        this.totalprice = totalprice;
        this.company = company;
    }

//    void printInfo() {
//        System.out.println(
//            "Code: " + code +
//            " | Amount: " + count +
//            " | Karat: " + karat +
//            " | Type: " + type +
//            " | Total Price: " + totalprice +
//            " | Company: " + company+
//            " | Time: " + time
//        );
//    }
    
    static void addToSold(String code, BigDecimal count, BigDecimal price, String company) throws SQLException {
    if (code == null || count == null || price == null) {
        return;
    }
    String url = "";
    String user = "";
    String password = ""; 
    try(Connection con = DriverManager.getConnection(url, user, password)){
    String karat = null;
    String type = null;

    String selectSql = "SELECT karat, type  FROM product WHERE code = ?";
    try (PreparedStatement ps = con.prepareStatement(selectSql)) {
        ps.setString(1, code.trim());
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                karat = rs.getString("karat");
                type = rs.getString("type");
            }
        }
    }

    if (karat == null && type == null) {
        System.out.println("Product not found: " + code);
        return;
    }

    String insertSql = "INSERT INTO SoldProduct (code, count, karat, type, totalprice, company, time) VALUES (?, ?, ?, ?, ?, ?, ?)";
    try (PreparedStatement ps = con.prepareStatement(insertSql)) {
        ps.setString(1, code.trim());
        ps.setBigDecimal(2, count);
        ps.setString(3, karat);
        ps.setString(4, type);
        ps.setBigDecimal(5, price);
        ps.setString(6, company);
        LocalDateTime time=LocalDateTime.now();
        ps.setObject(7, time);
        ps.executeUpdate();
    }
    }
    SoldProduct.totalPriceOfSold = SoldProduct.totalPriceOfSold.add(price);
}
    
    
    List<SoldProduct> showSoldProducts(Connection con) throws SQLException {
    List<SoldProduct> list = new ArrayList<>();
    SoldProduct.totalPriceOfSold = BigDecimal.ZERO;

    String sql = "SELECT code, count, karat, type, totalprice, company, time FROM SoldProduct";
    try (PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            BigDecimal rowPrice = rs.getBigDecimal("totalprice");
            if (rowPrice == null) {
                rowPrice = BigDecimal.ZERO;
            }

            SoldProduct sp = new SoldProduct(
                rs.getString("code"),
                rs.getBigDecimal("count"),
                rs.getString("karat"),
                rs.getString("type"),
                rowPrice,
                rs.getString("company")
            );
            sp.Time=rs.getObject("time",LocalDateTime.class);

            list.add(sp);
            SoldProduct.totalPriceOfSold = SoldProduct.totalPriceOfSold.add(rowPrice);
        }
    }

    System.out.println("Total Price Of Sold: " + SoldProduct.totalPriceOfSold);
    return list;
}
    
}






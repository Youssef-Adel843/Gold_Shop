package oop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class SoldProduct {
    String code;
    BigDecimal amount;
    String karat;
    String type;
    BigDecimal totalprice;
    String company;
    static BigDecimal totalPriceOfSold = BigDecimal.ZERO;

    SoldProduct(String code, BigDecimal amount, String karat, String type, BigDecimal totalprice, String company) {
        this.code = code;
        this.amount = amount;
        this.karat = karat;
        this.type = type;
        this.totalprice = totalprice;
        this.company = company;
    }

    void printInfo() {
        System.out.println(
            "Code: " + code +
            " | Amount: " + amount +
            " | Karat: " + karat +
            " | Type: " + type +
            " | Total Price: " + totalprice +
            " | Company: " + company
        );
    }
    
    static void addToSold(String code, BigDecimal qty, BigDecimal price, String company) throws SQLException {
    if (code == null || qty == null || price == null) {
        return;
    }
    String url = "";
    String user = "root";
    String password = "1234"; 
    Connection con = DriverManager.getConnection(url, user, password);
    String karat = null;
    String type = null;

    String selectSql = "SELECT karat, metal FROM product WHERE code = ?";
    try (PreparedStatement ps = con.prepareStatement(selectSql)) {
        ps.setString(1, code.trim());
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                karat = rs.getString("karat");
                type = rs.getString("metal");
            }
        }
    }

    if (karat == null && type == null) {
        System.out.println("Product not found: " + code);
        return;
    }

    String insertSql = "INSERT INTO SoldProduct (code, amount, karat, type, totalprice, company) VALUES (?, ?, ?, ?, ?, ?)";
    try (PreparedStatement ps = con.prepareStatement(insertSql)) {
        ps.setString(1, code.trim());
        ps.setBigDecimal(2, qty);
        ps.setString(3, karat);
        ps.setString(4, type);
        ps.setBigDecimal(5, price);
        ps.setString(6, company);
        ps.executeUpdate();
    }

    SoldProduct.totalPriceOfSold = SoldProduct.totalPriceOfSold.add(price);
}
    
    
    List<SoldProduct> showSoldProducts(Connection con) throws SQLException {
    List<SoldProduct> list = new ArrayList<>();
    SoldProduct.totalPriceOfSold = BigDecimal.ZERO;

    String sql = "SELECT code, amount, karat, type, totalprice, company FROM SoldProduct";
    try (PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            BigDecimal rowPrice = rs.getBigDecimal("totalprice");
            if (rowPrice == null) {
                rowPrice = BigDecimal.ZERO;
            }

            SoldProduct sp = new SoldProduct(
                rs.getString("code"),
                rs.getBigDecimal("amount"),
                rs.getString("karat"),
                rs.getString("type"),
                rowPrice,
                rs.getString("company")
            );

            list.add(sp);
            SoldProduct.totalPriceOfSold = SoldProduct.totalPriceOfSold.add(rowPrice);
            sp.printInfo();
        }
    }

    System.out.println("Total Price Of Sold: " + SoldProduct.totalPriceOfSold);
    return list;
}
    
}






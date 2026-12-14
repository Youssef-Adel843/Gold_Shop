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
import java.time.LocalDateTime;


public class SoldProduct {
    String url = "";
    String user = "";
    String password = ""; 
    String code;
    BigDecimal count;
    String karat;
    String type;
    BigDecimal totalprice;
    String company;
    LocalDateTime Time;

    SoldProduct(String code, BigDecimal count, String karat, String type, BigDecimal totalprice, String company) {
        this.code = code;
        this.count = count;
        this.karat = karat;
        this.type = type;
        this.totalprice = totalprice;
        this.company = company;
    }


    
    static void addToSold(String code, BigDecimal count, BigDecimal price, String company) throws SQLException {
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
}
    
    
    List<SoldProduct> showSoldProducts(){
    List<SoldProduct> list = new ArrayList<>();

    String sql = "SELECT * FROM SoldProduct";
    try (
	Connection con = DriverManager.getConnection(url, user, password);
	PreparedStatement pstmt = con.prepareStatement(sql);
	ResultSet rs = pstmt.executeQuery()
			) {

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
        }
    }catch (Exception e) {
   System.out.println("Error in Show Sold Product");}

    return list;
}
    
}






package oop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.Scanner;

class MainMethod {
        String url = "";
	String user = "";
	String password = ""; 
	public  List<Product> getAllProducts() {
		List<Product> products = new ArrayList<>();
		String sql = "SELECT * FROM product";

		try (
				Connection con = DriverManager.getConnection(url, user, password);
				PreparedStatement pstmt = con.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()
			) {
			while (rs.next()) {
                                Product p =(rs.getString("company")==null)?new DynamicProduct():new StaticProduct();
				p.code=rs.getString("code");
	                        p.item=rs.getString("item");
	                        p.type=rs.getString("type");
                                p.karat=rs.getString("karat");
	                        p.count=rs.getBigDecimal("count");
	                        p.weight=rs.getBigDecimal("weight");
	                        p.labor=rs.getBigDecimal("labor");
	                        p.setPriceSell(rs.getBigDecimal("priceSell"));
	                        p.setPriceBuy(rs.getBigDecimal("priceBuy"));
	                        p.company=rs.getString("company");
				products.add(p);
			}
		} catch (Exception e) {
			System.out.println("خطأ أثناء قراءة المنتجات: " + e.getMessage());
		}

		return products;
	}
    
    public  boolean updateProduct(String code) {
    String sql="SELECT item , type , karat , count , weight , labor FROM code = ?";
    String sqlUpdate = "UPDATE product SET item = ?, type = ?, karat = ?, count = ?, weight = ?, labor = ?  WHERE code = ?";
    String item = null;
    String type=null;
    String karat=null;
    BigDecimal count=null;
    BigDecimal weight=null;
    BigDecimal labor=null;
    try (
	Connection con = DriverManager.getConnection(url, user, password);
	PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()
			){
    if(rs.next()){
    item = rs.getString("item");
    type = rs.getString("type");
    karat = rs.getString("karat");
    count= rs.getBigDecimal("count");
    weight = rs.getBigDecimal("weight");
    labor = rs.getBigDecimal("labor");}
    }catch (Exception e) {
			System.out.println("خطأ أثناء قراءة المنتجات: " + e.getMessage());
		}
    Scanner sc = new Scanner(System.in);
    String i=sc.nextLine().trim();
    String t=sc.nextLine().trim();
    String k=sc.nextLine().trim();
    BigDecimal c=sc.nextBigDecimal();
    BigDecimal w=sc.nextBigDecimal();
    BigDecimal l=sc.nextBigDecimal();
    try (
        Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement pstmt = con.prepareStatement(sql)
    ) {
        pstmt.setString(1, (i==null)?item:i);
        pstmt.setString(2, (t==null)?type:t);
        pstmt.setString(3, (k==null)?karat:k);
        pstmt.setBigDecimal(4, (c==null)?count:c);
        pstmt.setBigDecimal(5, (w==null)?weight:w);
        pstmt.setBigDecimal(6, (l==null)?labor:l);
        pstmt.setString(10, code); 
        

        int rowsAffected = pstmt.executeUpdate();
        return rowsAffected > 0; 

    } catch (Exception e) {
        System.out.println("خطأ أثناء تعديل المنتج: " + e.getMessage());
        return false;
    }
}
 


 public  boolean addProduct() {
    String sql = "INSERT INTO products (code, item, type, karat, count, weight, labor,priceSell,priceBuy,company) VALUES (?, ?, ?, ?, ?, ?, ?,?,?,?)";
    Scanner sc = new Scanner(System.in);
    String code=sc.nextLine().trim();
    String item=sc.nextLine().trim();
    String type=sc.nextLine().trim();
    String karat=sc.nextLine().trim();
    BigDecimal count=sc.nextBigDecimal();
    BigDecimal weight=sc.nextBigDecimal();
    BigDecimal labor=sc.nextBigDecimal();
    BigDecimal priceSell=sc.nextBigDecimal();
    BigDecimal priceBuy=sc.nextBigDecimal();
    String company=sc.nextLine().trim();
    try (
        Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement pstmt = con.prepareStatement(sql)
    ) {
        pstmt.setString(1, code);
        pstmt.setString(2, item);
        pstmt.setString(3, type);
        pstmt.setString(4, karat);
        pstmt.setBigDecimal(5, count);
        pstmt.setBigDecimal(6, weight);
        pstmt.setBigDecimal(7, labor);
        pstmt.setBigDecimal(8, priceSell);
        pstmt.setBigDecimal(9, priceBuy);
        pstmt.setString(10, company); 

        int rowsAffected = pstmt.executeUpdate();
        return rowsAffected > 0; 

    } catch (Exception e) {
        System.out.println("خطأ أثناء إضافة المنتج: " + e.getMessage());
        return false;
    }
}



void update() {
    List<String[]> items = new ArrayList<>();
    String sql = "SELECT type, karat FROM product";
    String updateSql = "UPDATE product SET priceSell = ?, priceBuy = ? WHERE type = ? AND karat = ?";

    try (Connection con = DriverManager.getConnection(url, user, password)) {
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                addUniqueItem(items, rs.getString("type"), rs.getString("karat"));
            }
        }

        boolean previousAutoCommit = con.getAutoCommit();
        con.setAutoCommit(false);

        try {
            try (PreparedStatement updatePs = con.prepareStatement(updateSql)) {
                for (String[] item : items) {
                    String type = item[0];
                    String karat = item[1];
                    BigDecimal[] price = getGramPrice(type, karat);

                    if (price == null || price[0] == null || price[1] == null) {
                        continue;
                    }

                    updatePs.setBigDecimal(1, price[1].setScale(2, RoundingMode.HALF_UP));
                    updatePs.setBigDecimal(2, price[0].setScale(2, RoundingMode.HALF_UP));
                    updatePs.setString(3, type);
                    updatePs.setString(4, karat);
                    updatePs.addBatch();
                }

                updatePs.executeBatch();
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

        items.clear();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public static void addUniqueItem(List<String[]> items, String type, String karat) {
    if (items == null || type == null || karat == null) {
        return;
    }

    String t = type.trim();
    String k = karat.trim();

    for (String[] existing : items) {
        if (existing[0] != null && existing[1] != null
            && existing[0].equalsIgnoreCase(t)
            && existing[1].equalsIgnoreCase(k)) {
            return;
        }
    }

    items.add(new String[]{t, k});
}


BigDecimal[] getGramPrice(String type, String karat) {
        String apiKey = "goldapi-6d9e702826bb6998fb33cf37d0fa53d6-io";
        String symbol = ("g".equalsIgnoreCase(type))? "XAU":"XAG";
        String curr = "EGP";
        String date = "";
        String safeKarat=(symbol=="XAG")? "24":karat;
        try {
            String urlString = String.format("https://www.goldapi.io/api/price/%s/%s%s", symbol, curr, date);
            URL urlApi = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) urlApi.openConnection();

            connection.setRequestMethod("GET");
            connection.setRequestProperty("x-access-token", apiKey);
            connection.setRequestProperty("Content-Type", "application/json");

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream())
            );

            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = reader.readLine()) != null) {
                response.append(inputLine);
            }

            reader.close();
            connection.disconnect();

            String json=response.toString();
            
            String cleanKarat = (safeKarat != null) ? safeKarat.trim()+ "k" : "24k";
Pattern pattern = Pattern.compile("\"melt_price_per_gram\"\\s*:\\s*\\{[^}]\"" + Pattern.quote(cleanKarat) + "\"\\s:\\s*(\\d+(?:\\.\\d+)?)");
Matcher matcher = pattern.matcher(json);
boolean found=matcher.find();
if(found){
BigDecimal karatPrice = new BigDecimal(matcher.group(1)); 
if (found && "g".equalsIgnoreCase(type)){
    return new BigDecimal[]{karatPrice, karatPrice.add(new BigDecimal("50"))};
}else if(found && "s".equalsIgnoreCase(type)){
		karatPrice=karatPrice.multiply(new BigDecimal(karat))
        .divide(new BigDecimal("999"), 4, RoundingMode.HALF_UP);
        return new BigDecimal[]{karatPrice, karatPrice.add(new BigDecimal("3"))}; 
		} 
		else{return new BigDecimal[2];} }
else {return new BigDecimal[2];}

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return new BigDecimal[2];
        }
    }
}
    




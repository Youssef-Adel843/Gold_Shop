package org.example.shop_job2;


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

class MainMethod {
        String url = "";
		String user = "";
		String password = ""; 
	public  List<Product> getAllProducts() {
		List<Product> products = new ArrayList<>();
		String sql = "SELECT code,item,type,karat,count,weight,labor, priceSell,priceBuy,company FROM product";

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
    
    public  boolean updateProduct(Product p) {
    String sql = "UPDATE product SET item = ?, type = ?, karat = ?, count = ?, weight = ?, labor = ? ,priceSell=?,priceBuy=?,company=? WHERE code = ?";

    try (
        Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement pstmt = con.prepareStatement(sql)
    ) {
        pstmt.setString(1, p.item);
        pstmt.setString(2, p.type);
        pstmt.setString(3, p.karat);
        pstmt.setBigDecimal(4, p.count);
        pstmt.setBigDecimal(5, p.weight);
        pstmt.setBigDecimal(6, p.labor);
        pstmt.setBigDecimal(7, p.getPriceSell());
        pstmt.setBigDecimal(8, p.getPriceBuy());
        pstmt.setString(9, p.company); 
        pstmt.setString(10, p.code); 
        

        int rowsAffected = pstmt.executeUpdate();
        return rowsAffected > 0; 

    } catch (Exception e) {
        System.out.println("خطأ أثناء تعديل المنتج: " + e.getMessage());
        return false;
    }
}
 


 public  boolean addProduct(Product p) {
    String sql = "INSERT INTO products (code, item, type, karat, count, weight, labor,priceSell,priceBuy,company) VALUES (?, ?, ?, ?, ?, ?, ?,?,?,?)";

    try (
        Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement pstmt = con.prepareStatement(sql)
    ) {
        pstmt.setString(1, p.code);
        pstmt.setString(2, p.item);
        pstmt.setString(3, p.type);
        pstmt.setString(4, p.karat);
        pstmt.setBigDecimal(5, p.count);
        pstmt.setBigDecimal(6, p.weight);
        pstmt.setBigDecimal(7, p.labor);
        pstmt.setBigDecimal(8, p.getPriceSell());
        pstmt.setBigDecimal(9, p.getPriceBuy());
        pstmt.setString(10, p.company); 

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
    String updateSql = "UPDATE product SET price_sell = ?, price_buy = ? WHERE type = ? AND karat = ?";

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
        if (existing != null && existing.length >= 2
                && existing[0] != null && existing[1] != null
                && existing[0].equalsIgnoreCase(t)
                && existing[1].equalsIgnoreCase(k)) {
            return;
        }
    }

    items.add(new String[]{t, k});
}


BigDecimal[] getGramPrice(String type, String karat) {
        String apiKey = "goldapi-6d9e702826bb6998fb33cf37d0fa53d6-io";
         String symbol = (type=="g" || type=="G")? "XAU":"XAG";
        String curr = "EGP";
        String date = "";
        String safeKarat=(type=="s" || type=="S")? "24":karat;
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

            String cleanKarat = (safeKarat != null && !safeKarat.isBlank())
                    ? safeKarat.trim() + "k" : "24k";

            Pattern pattern = Pattern.compile(
                    "\"melt_price_per_gram\"\\s*:\\s*\\{[^}]\"" + Pattern.quote(cleanKarat) + "\"\\s:\\s*(\\d+(?:\\.\\d+)?)"
            );
Matcher matcher = pattern.matcher(json);
boolean found=matcher.find();
if(found){
BigDecimal karatPrice = new BigDecimal(matcher.group(1)); 
if (found && ("g".equals(type) || "G".equals(type))){
    return new BigDecimal[]{karatPrice, karatPrice.add(new BigDecimal("50"))};
}else if(found && ("s".equals(type) || "S".equals(type))){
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
    




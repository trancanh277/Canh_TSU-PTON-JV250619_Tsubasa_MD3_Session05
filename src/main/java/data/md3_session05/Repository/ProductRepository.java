package data.md3_session05.Repository;

import data.md3_session05.Model.Product;
import data.md3_session05.Util.ConnectionPR;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {

    public List<Product> getProductsPaged(int page, int pageSize) {
        Connection conn = null;
        CallableStatement callSt = null;
        int offset = (page - 1) * pageSize;

        try {
            conn = ConnectionPR.openConnection();
            callSt = conn.prepareCall("{call find_products_paged(?,?)}");
            callSt.setInt(1, offset);
            callSt.setInt(2, pageSize);

            List<Product> products = new ArrayList<>();
            ResultSet rs = callSt.executeQuery();
            while (rs.next()) {
                Product p = new Product();
                p.setId(rs.getInt("id"));
                p.setProductName(rs.getString("productName"));
                p.setPrice(rs.getDouble("price"));
                p.setStock(rs.getInt("stock"));
                p.setDescription(rs.getString("description"));
                products.add(p);
            }
            return products;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionPR.closeConnection(conn, callSt);
        }
        return null;
    }

    public int getTotalProducts() {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionPR.openConnection();
            callSt = conn.prepareCall("{call count_all_products()}");
            ResultSet rs = callSt.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionPR.closeConnection(conn, callSt);
        }
        return 0;
    }

    public boolean addToCart(int productId, int quantity) {
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionPR.openConnection();
            callSt = conn.prepareCall("{call add_or_update_cart(?,?)}");
            callSt.setInt(1, productId);
            callSt.setInt(2, quantity);
            return callSt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionPR.closeConnection(conn, callSt);
        }
        return false;
    }
    public Product getProductById(int id) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = ConnectionPR.openConnection();
            callSt = conn.prepareCall("{call find_product_by_id(?)}");
            callSt.setInt(1, id);
            ResultSet rs = callSt.executeQuery();
            if (rs.next()) {
                Product p = new Product();
                p.setId(rs.getInt("id"));
                p.setProductName(rs.getString("productName"));
                p.setPrice(rs.getDouble("price"));
                p.setStock(rs.getInt("stock"));
                p.setDescription(rs.getString("description"));
                return p;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnectionPR.closeConnection(conn, callSt);
        }
        return null;
    }


}
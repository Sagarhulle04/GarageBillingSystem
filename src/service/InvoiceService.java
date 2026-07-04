package service;

import config.DbConfig;
import entity.Invoice;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceService {

    public void addInvoice(Invoice invoice) throws SQLException
    {
        Connection conn = DbConfig.getConnection();
        PreparedStatement ps =
                conn.prepareStatement("INSERT INTO invoice (customer_id,vehicle_id,service_id) VALUES (?,?,?)");
        ps.setInt(1,invoice.getCustomerId());
        ps.setInt(2,invoice.getVechileId());
        ps.setInt(3,invoice.getServiceId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    public List<Invoice> getListOfInvoice() throws SQLException {
        List<Invoice> list = new ArrayList<>();

        Connection con = DbConfig.getConnection();

        Statement statement = con.createStatement();

        ResultSet rs = statement.executeQuery("SELECT * FROM invoice");

        while(rs.next()) {
            list.add(new Invoice(rs.getInt("id"), rs.getInt("customer_id"), rs.getInt("vechile_id"), rs.getInt("service_id")));
        }

        return list;
    }
}

package service;

import config.DbConfig;
import entity.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    public  void addCustomer(Customer customer) throws SQLException {
        Connection con = DbConfig.getConnection();

        String query = "insert into customer (name, phone) values (?,?)";

        PreparedStatement preparedStatement = con.prepareStatement(query);

        preparedStatement.setString(1,  customer.getName());
        preparedStatement.setString(2, customer.getPhone());

        preparedStatement.executeUpdate();

        preparedStatement.close();
        con.close();
    }

    public List<Customer> getListOfCustomers() throws SQLException {
        List<Customer> list = new ArrayList<>();

        Connection con = DbConfig.getConnection();

        Statement statement = con.createStatement();

        ResultSet rs = statement.executeQuery("select  * from customer");

        while(rs.next()) {
            list.add(new Customer(rs.getInt("id"), rs.getString("name"), rs.getInt("age")));
        }

        return list;
    }
}

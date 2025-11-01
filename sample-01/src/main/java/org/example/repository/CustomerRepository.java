package org.example.repository;

import org.example.model.DTO.CustomerDTO;
import java.sql.*;

public class CustomerRepository {

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/ThogaKade", "root", "12344321");
    }

    public ResultSet getAll() throws SQLException {
        Connection connection = getConnection();
        String sql = "SELECT * FROM Customer";
        PreparedStatement pst = connection.prepareStatement(sql);
        return pst.executeQuery();
    }

    public ResultSet searchCustomer(String id) throws SQLException {
        Connection connection = getConnection();
        String sql = "SELECT * FROM Customer WHERE id = ?";
        PreparedStatement pst = connection.prepareStatement(sql);
        pst.setString(1, id);
        return pst.executeQuery();
    }

    public boolean addCustomer(CustomerDTO customer) throws SQLException {
        Connection connection = getConnection();
        String sql = "INSERT INTO Customer (id, name, address, salary) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = connection.prepareStatement(sql);
        pst.setString(1, customer.getCust_id());
        pst.setString(2, customer.getName());
        pst.setString(3, customer.getAddress());
        pst.setString(4, String.valueOf(customer.getSalary()));
        return pst.executeUpdate() > 0;
    }
    
    public boolean updateCustomer(String id, CustomerDTO customer) throws SQLException {
        Connection connection = getConnection();
        String sql = "UPDATE Customer SET name=?, address=?, salary=? WHERE id=?";
        PreparedStatement pst = connection.prepareStatement(sql);
        pst.setString(1, customer.getName());
        pst.setString(2, customer.getAddress());
        pst.setString(3, String.valueOf(customer.getSalary()));
        pst.setString(4, id);
        return pst.executeUpdate() > 0;
    }

    public boolean deleteCustomer(String id) throws SQLException {
        Connection connection = getConnection();
        String sql = "DELETE FROM Customer WHERE id = ?";
        PreparedStatement pst = connection.prepareStatement(sql);
        pst.setString(1, id);
        return pst.executeUpdate() > 0;
    }
}

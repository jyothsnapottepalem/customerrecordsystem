package com.codegnan.web.dao;

import com.codegnan.web.model.Customer;
import com.codegnan.web.exception.CustomerNotFoundException;
import com.codegnan.web.connection.DbConnection;

import java.sql.*;
import java.util.*;

public class CustomerDaoImpl implements CustomerDao {

    // ============ SAVE ============

    @Override
    public void save(Customer customer) {

        String sql = "INSERT INTO customer (id, name, address) VALUES (?, ?, ?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customer.getId());
            ps.setString(2, customer.getName());
            ps.setString(3, customer.getAddress());

            ps.executeUpdate();

            System.out.println("Customer saved: " + customer.getName());

        } catch (SQLException e) {
            System.out.println("Save failed: " + e.getMessage());
        }
    }

    // ============ FIND ALL ============

    @Override
    public List<Customer> findAll() {

        List<Customer> list = new ArrayList<>();

        String sql = "SELECT * FROM customer";

        try (Connection con = DbConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                list.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("address")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Fetch failed: " + e.getMessage());
        }

        return list;
    }

    // ============ FIND BY ID ============

    @Override
    public Customer findById(int id) throws CustomerNotFoundException {

        String sql = "SELECT * FROM customer WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("address")
                );

            } else {
                throw new CustomerNotFoundException("ID not found: " + id);
            }

        } catch (SQLException e) {
            throw new CustomerNotFoundException("DB Error: " + e.getMessage());
        }
    }

    // ============ UPDATE ============

    @Override
    public void update(Customer customer) throws CustomerNotFoundException {

        String sql = "UPDATE customer SET name=?, address=? WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getAddress());
            ps.setInt(3, customer.getId());

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new CustomerNotFoundException("ID not found: " + customer.getId());
            }

            System.out.println("Updated: " + customer.getName());

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // ============ DELETE ============

    @Override
    public void deleteById(int id) throws CustomerNotFoundException {

        String sql = "DELETE FROM customer WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new CustomerNotFoundException("ID not found: " + id);
            }

            System.out.println("Deleted ID: " + id);

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }
}
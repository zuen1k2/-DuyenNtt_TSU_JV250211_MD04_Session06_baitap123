package com.example.session06.repository;

import com.example.session06.model.Customer;
import com.example.session06.model.ROLE;
import com.example.session06.util.ConnectionDB;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;


@Repository
public class CustomerRepository {
    public Customer login (String username, String password){
        Connection conn = null;
      CallableStatement callSt = null;
        try{
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call login (?,?)}");
            callSt.setString(1,username);
            callSt.setString(2,password);
            ResultSet rs = callSt.executeQuery();
            if(rs.next()){
                Customer customer = new Customer();
                customer.setId(rs.getLong("customer_id"));
                customer.setUsername(rs.getString("username"));
                customer.setPhone(rs.getString("phone"));
                customer.setAddress(rs.getString("address"));
                customer.setGender(rs.getString("gender"));
                customer.setEmail(rs.getString("email"));
                customer.setRole(ROLE.valueOf(rs.getString("role")));
                return customer;
            }else {
                return null;
            }
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}

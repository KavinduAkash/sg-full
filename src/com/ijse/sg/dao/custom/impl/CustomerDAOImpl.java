/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ijse.sg.dao.custom.impl;

import com.ijse.sg.dao.custom.CustomerDAO;
import com.ijse.sg.db.DBConnection;
import com.ijse.sg.dto.CustomerDTO;
import com.ijse.sg.entity.CustomerEntity;
import com.ijse.sg.entity.ItemEntity;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kavinduakash
 */
public class CustomerDAOImpl implements CustomerDAO {
    
    @Override
    public boolean save(CustomerEntity customerEntity) throws Exception {
    
        Connection conn = DBConnection.getInstance().getConnection();
            
            if(conn!=null) {
                // =================  Prepared Statement ==================
                
                String sql = "INSERT INTO customers(id, name, email, address) VALUES (?,?,?,?)";
                
                PreparedStatement stm = conn.prepareStatement(sql);
                
                stm.setInt(1, customerEntity.getId());
                stm.setString(2, customerEntity.getName());
                stm.setString(3, customerEntity.getEmail());
                stm.setString(4, customerEntity.getAddress());
                
                // =================  Prepared Statement ==================
                
                int result = stm.executeUpdate(sql);
               
                return result > 0;
            }
       
            return false;   
    }
    
    @Override
    public boolean update(CustomerEntity customerEntity) throws Exception {
            boolean rs = false;

            Connection conn = DBConnection.getInstance().getConnection();
            
            if(conn!=null) {
                
                String sql = "UPDATE customers SET name=?, email=?, address=? WHERE id=?";
                
                PreparedStatement stm = conn.prepareStatement(sql);
                
                stm.setString(1, customerEntity.getName());
                stm.setString(2, customerEntity.getEmail());
                stm.setString(3, customerEntity.getAddress());
                stm.setInt(4, customerEntity.getId());
                
                int result = stm.executeUpdate(sql);
                
                rs = result > 0;
            }
            
            return rs;
    }
    
    @Override
    public boolean delete(int id) throws Exception {
            boolean rs = false;
        
            Connection conn = DBConnection.getInstance().getConnection();
            
            if(conn!=null) {
                
                String sql = "DELETE FROM customers WHERE id=?";
            
                PreparedStatement stm = conn.prepareStatement(sql);
                
                stm.setInt(1, id);
                
                int result = stm.executeUpdate(sql);
                
                rs = result > 0;
                
            }
      
            return rs;
    }
    
    @Override
    public List<CustomerEntity> getAll() throws Exception {
    
            List<CustomerEntity> entities = new ArrayList<>();
            Connection conn = DBConnection.getInstance().getConnection();
            
            if(conn!=null) {
                
                String sql = "SELECT * FROM customers";
                
                Statement stm = conn.createStatement();
                
                ResultSet result = stm.executeQuery(sql);
            
                while(result.next()) {
                    int id = result.getInt("id");
                    String name = result.getString("name");
                    String email = result.getString("email");
                    String address = result.getString("address");
                    
                    CustomerEntity customerEntity = new CustomerEntity(id, name, email, address);
                    entities.add(customerEntity);
                }
            }
        
            return entities;
        
    }

    @Override
    public CustomerEntity search(int id) throws Exception {
        CustomerEntity entity = null;
        
            Connection conn = DBConnection.getInstance().getConnection();
            
            if(conn!=null) {
                
                String sql = "SELECT * FROM customers WHERE id=?";
                
                PreparedStatement stm = conn.prepareStatement(sql);
                stm.setInt(1, id);
                
                ResultSet result = stm.executeQuery(sql);
            
                while(result.next()) {
                    int cid = result.getInt("id");
                    String name = result.getString("name");
                    String email = result.getString("email");
                    String address = result.getString("address");
                    
                    entity = new CustomerEntity(cid, name, email, address);
                }
                
            }
        
            return entity;
    }
    
    
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ijse.sg.dao;

import com.ijse.sg.db.DBConnection;
import com.ijse.sg.dto.CustomerDTO;
import com.ijse.sg.entity.CustomerEntity;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author kavinduakash
 */
public class CustomerDAOImpl {
    
    public boolean saveCustomer(CustomerEntity customerEntity) throws Exception {
    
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
    
}

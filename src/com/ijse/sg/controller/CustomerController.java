/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ijse.sg.controller;

import com.ijse.sg.dao.CrudDAO;
import com.ijse.sg.dao.DAOFactory;
import com.ijse.sg.dao.custom.CustomerDAO;
import com.ijse.sg.dao.custom.impl.CustomerDAOImpl;
import com.ijse.sg.db.DBConnection;
import com.ijse.sg.dto.CustomerDTO;
import com.ijse.sg.entity.CustomerEntity;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kavinduakash
 */
public class CustomerController {
    
     //private final CrudDAO<CustomerEntity> customerDAO = new CustomerDAOImpl();
     
     CustomerDAO customerDAO = (CustomerDAO)DAOFactory.getInstance().getDAO(DAOFactory.DAOType.CUSTOMER);
   
    
    public boolean saveCustomer(CustomerDTO dto) throws Exception {
        
        CustomerEntity customerEntity = convertCustomerDTOToCustomerEntity(dto);
        
        boolean result = customerDAO.save(customerEntity);
        return result;
            
    }
    
    public boolean updateCustomer(CustomerDTO dto) throws Exception {
        
        CustomerEntity customerEntity = convertCustomerDTOToCustomerEntity(dto);
        
        boolean result = customerDAO.update(customerEntity);
        return result;
        
    }
    
    public boolean deleteCustomer(int id) throws Exception {
        
        boolean result = customerDAO.delete(id);
        return result;
        
    }
    
    public List<CustomerDTO> getCustomers() throws Exception {
               
        List<CustomerEntity> customerEntites = customerDAO.getAll();
        
        List<CustomerDTO> customerDTOs = new ArrayList<>();
        
        for(CustomerEntity customerEntity : customerEntites) {
            CustomerDTO customerDTO = convertCustomerEntityToCustomerDTO(customerEntity);
            customerDTOs.add(customerDTO);
        }
        
        return customerDTOs;
            
    }
    
    private CustomerEntity convertCustomerDTOToCustomerEntity(CustomerDTO dto) {
        return new CustomerEntity(dto.getId(), dto.getName(), dto.getEmail(), dto.getAddress());
    }
    
    private CustomerDTO convertCustomerEntityToCustomerDTO(CustomerEntity customerEntity) {
        return new CustomerDTO(customerEntity.getId(), customerEntity.getName(), customerEntity.getEmail(), customerEntity.getAddress());
    }
    
}

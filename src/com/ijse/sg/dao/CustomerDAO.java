/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ijse.sg.dao;

import com.ijse.sg.entity.CustomerEntity;
import java.util.List;

/**
 *
 * @author kavinduakash
 */
public interface CustomerDAO {
    public boolean saveCustomer(CustomerEntity customerEntity) throws Exception;
    public boolean updateCustomer(CustomerEntity customerEntity) throws Exception;
    public boolean deleteCustomer(int id) throws Exception;
    public List<CustomerEntity> getAllCustomers() throws Exception;
}

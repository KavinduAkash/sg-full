/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ijse.sg.dao;

import com.ijse.sg.dao.custom.impl.CustomerDAOImpl;
import com.ijse.sg.dao.custom.impl.ItemDAOImpl;

/**
 *
 * @author kavinduakash
 */
public class DAOFactory {
    
    private static DAOFactory daoFactory;
    
    private DAOFactory() {
    
    }
    
    public static DAOFactory getInstance() {
        return (daoFactory==null) ? daoFactory = new DAOFactory() : daoFactory;
    }
    
    public static enum DAOType {
        CUSTOMER, ITEM, ORDER, ORDER_ITEMS
    }
    
    public SuperDAO getDAO(DAOType type) {
        switch(type) {
            case DAOType.CUSTOMER:
                return new CustomerDAOImpl();
            case DAOType.ITEM:
                return new ItemDAOImpl();
                
            /*case DAOType.ORDER:
                return new OrderDAOImpl();
            case DAOType.ORDER_ITEMS:
                return new OrderItemDAOImpl();*/
            
            default:
                return null;
            
        }
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ijse.sg.controller;

import com.ijse.sg.dao.CrudDAO;
import com.ijse.sg.dao.DAOFactory;
import com.ijse.sg.dao.custom.CustomerDAO;
import com.ijse.sg.dao.custom.ItemDAO;
import com.ijse.sg.dao.custom.impl.ItemDAOImpl;
import com.ijse.sg.db.DBConnection;
import com.ijse.sg.dto.ItemDTO;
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
public class ItemController {
   
    ItemDAO itemDAO = (ItemDAO)DAOFactory.getInstance().getDAO(DAOFactory.DAOType.ITEM);
    
    public boolean saveItem(ItemDTO dto) throws Exception {
        ItemEntity itemEntity = convertItemDTOToItemEntity(dto);
        boolean result = itemDAO.save(itemEntity);
        return result;
    }
    
    public boolean updateItem(ItemDTO dto) throws Exception {
        ItemEntity itemEntity = convertItemDTOToItemEntity(dto);
        boolean result = itemDAO.update(itemEntity);
        return result;
    }
    
    public boolean deleteItem(int id) throws Exception {
        boolean result = itemDAO.delete(id);
        return result;
    }
    
    public List<ItemDTO> getItems() throws Exception {
        List<ItemEntity> itemEntities = itemDAO.getAll();
        
        List<ItemDTO> itemDTOs = new ArrayList<>();
        for(ItemEntity entity : itemEntities) {
            ItemDTO dto = convertItemEntityToItemDTO(entity);
            itemDTOs.add(dto);
        }
        
        return itemDTOs;
    }
    
    public ItemDTO getItemDetails(int id) throws Exception {
        ItemEntity entity = itemDAO.search(id);
        ItemDTO dto = convertItemEntityToItemDTO(entity);
        return dto;
    }
    
    private ItemEntity convertItemDTOToItemEntity(ItemDTO dto) {
        return new ItemEntity(dto.getId(), dto.getName(), dto.getQty(), dto.getPrice());
    }
    
    private ItemDTO convertItemEntityToItemDTO(ItemEntity entity) {
        return new ItemDTO(entity.getId(), entity.getName(), entity.getQty(), entity.getPrice());
    }
    
}

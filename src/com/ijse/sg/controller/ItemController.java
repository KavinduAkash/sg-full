/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ijse.sg.controller;

import com.ijse.sg.dao.ItemDAO;
import com.ijse.sg.dao.ItemDAOImpl;
import com.ijse.sg.db.DBConnection;
import com.ijse.sg.dto.ItemDTO;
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
    
    private final ItemDAO itemDAO = new ItemDAOImpl();
    
    public boolean saveItem(ItemDTO dto) throws Exception {
        ItemEntity itemEntity = convertItemDTOToItemEntity(dto);
        boolean result = itemDAO.saveItem(itemEntity);
        return result;
    }
    
    public boolean updateItem(ItemDTO dto) throws Exception {
        ItemEntity itemEntity = convertItemDTOToItemEntity(dto);
        boolean result = itemDAO.updateItem(itemEntity);
        return result;
    }
    
    public boolean deleteItem(int id) throws Exception {
        boolean result = itemDAO.deleteItem(id);
        return result;
    }
    
    public List<ItemDTO> getItems() throws Exception {
        List<ItemEntity> itemEntities = itemDAO.getAllItem();
        
        List<ItemDTO> itemDTOs = new ArrayList<>();
        for(ItemEntity entity : itemEntities) {
            ItemDTO dto = convertItemEntityToItemDTO(entity);
            itemDTOs.add(dto);
        }
        
        return itemDTOs;
    }
    
    public ItemDTO getItemDetails(int id) throws Exception {
        ItemEntity entity = itemDAO.searchItem(id);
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

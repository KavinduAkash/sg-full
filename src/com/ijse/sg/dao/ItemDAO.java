/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.ijse.sg.dao;

import com.ijse.sg.entity.ItemEntity;
import java.util.List;

/**
 *
 * @author kavinduakash
 */
public interface ItemDAO {
    public boolean saveItem(ItemEntity itemEntity) throws Exception;
    public boolean updateItem(ItemEntity itemEntity) throws Exception;
    public boolean deleteItem(int id) throws Exception;
    public List<ItemEntity> getAllItem() throws Exception;
    public ItemEntity searchItem(int id) throws Exception;
}

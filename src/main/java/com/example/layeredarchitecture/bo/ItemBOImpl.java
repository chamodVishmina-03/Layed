package com.example.layeredarchitecture.bo;

import com.example.layeredarchitecture.dao.CRUDUtil;
import com.example.layeredarchitecture.dao.custom.ItemDAO;
import com.example.layeredarchitecture.dao.custom.impl.ItemDAOImpl;
import com.example.layeredarchitecture.model.ItemDTO;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ItemBOImpl implements ItemBO {
    ItemDAO itemDAO = new ItemDAOImpl();
    public ArrayList<ItemDTO> getAll() throws  SQLException, ClassNotFoundException{
        return itemDAO.getAll();
    }

    @Override
    public boolean save(ItemDTO itemDTO)throws SQLException, ClassNotFoundException {
        return itemDAO.save(itemDTO);

    }
    @Override
    public boolean update(ItemDTO itemDTO)throws SQLException, ClassNotFoundException {
        return itemDAO.update(itemDTO);
    }
    @Override
    public boolean delete(String itemCode) throws SQLException, ClassNotFoundException {
        return itemDAO.delete(itemCode);
    }
    @Override
    public boolean exists(String itemCode) throws SQLException, ClassNotFoundException {
        return itemDAO.exists(itemCode);
    }
    @Override
    public  String generateNewID() throws SQLException, ClassNotFoundException {
        return itemDAO.generateNewID();
    }
    @Override
    public ItemDTO find(String itemCode) throws SQLException, ClassNotFoundException {
        return itemDAO.find(itemCode);
    }
}

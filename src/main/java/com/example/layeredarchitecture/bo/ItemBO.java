package com.example.layeredarchitecture.bo;

import com.example.layeredarchitecture.dao.CRUDUtil;
import com.example.layeredarchitecture.db.DBConnection;
import com.example.layeredarchitecture.model.ItemDTO;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public interface ItemBO {
    public ArrayList<ItemDTO> getAll() throws  SQLException, ClassNotFoundException ;
    public boolean save(ItemDTO itemDTO) throws SQLException, ClassNotFoundException ;
    public boolean update(ItemDTO itemDTO) throws SQLException, ClassNotFoundException ;
    public boolean delete(String itemCode) throws SQLException, ClassNotFoundException ;
    public boolean exists(String itemCode) throws SQLException, ClassNotFoundException ;
    public String generateNewID() throws SQLException, ClassNotFoundException ;
    public ItemDTO find(String itemCode) throws SQLException, ClassNotFoundException ;
}

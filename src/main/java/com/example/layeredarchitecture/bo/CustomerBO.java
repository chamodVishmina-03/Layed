package com.example.layeredarchitecture.bo;

import com.example.layeredarchitecture.dao.CRUDUtil;
import com.example.layeredarchitecture.model.CustomerDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public interface CustomerBO {
    public ArrayList<CustomerDTO> getAllxcustomer()throws SQLException, ClassNotFoundException;
    public boolean save(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException ;
    public boolean update(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException ;

    public boolean delete(String id) throws SQLException, ClassNotFoundException ;

    public String generateNewID() throws SQLException, ClassNotFoundException ;

    public boolean exists(String id) throws SQLException, ClassNotFoundException ;

    public CustomerDTO find(String id) throws SQLException, ClassNotFoundException ;

}

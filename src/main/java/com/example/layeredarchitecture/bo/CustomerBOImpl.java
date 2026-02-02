package com.example.layeredarchitecture.bo;

import com.example.layeredarchitecture.dao.custom.CustomerDAO;
import com.example.layeredarchitecture.dao.custom.impl.CustomerDAOImpl;
import com.example.layeredarchitecture.model.CustomerDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerBOImpl implements CustomerBO {
    CustomerDAO customerDAO = new CustomerDAOImpl();
    @Override
    public ArrayList<CustomerDTO> getAllxcustomer() throws SQLException, ClassNotFoundException {
        return customerDAO.getAll() ;
    }

    @Override
    public boolean save(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        return customerDAO.save(customerDTO);
    }
    @Override
    public boolean update(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        return customerDAO.update(customerDTO);
    }
    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return customerDAO.delete(id);
    }
    @Override
    public String generateNewID() throws SQLException, ClassNotFoundException {
        return generateNewID();
    }
    @Override
    public boolean exists(String id) throws SQLException, ClassNotFoundException {
        return customerDAO.exists(id);
    }
    @Override
    public CustomerDTO find(String id) throws SQLException, ClassNotFoundException {
        return customerDAO.find(id);
    }
}

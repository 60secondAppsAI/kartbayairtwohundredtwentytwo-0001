package com.kartbayairtwohundredtwentytwo.service;

import com.kartbayairtwohundredtwentytwo.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}
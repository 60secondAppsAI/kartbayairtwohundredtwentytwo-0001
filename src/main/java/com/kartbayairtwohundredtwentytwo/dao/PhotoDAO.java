package com.kartbayairtwohundredtwentytwo.dao;

import java.util.List;

import com.kartbayairtwohundredtwentytwo.dao.GenericDAO;
import com.kartbayairtwohundredtwentytwo.domain.Photo;





public interface PhotoDAO extends GenericDAO<Photo, Integer> {
  
	List<Photo> findAll();
	






}



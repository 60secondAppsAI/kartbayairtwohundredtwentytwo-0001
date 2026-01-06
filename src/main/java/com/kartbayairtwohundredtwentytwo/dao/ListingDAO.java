package com.kartbayairtwohundredtwentytwo.dao;

import java.util.List;

import com.kartbayairtwohundredtwentytwo.dao.GenericDAO;
import com.kartbayairtwohundredtwentytwo.domain.Listing;





public interface ListingDAO extends GenericDAO<Listing, Integer> {
  
	List<Listing> findAll();
	






}



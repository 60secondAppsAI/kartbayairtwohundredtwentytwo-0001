package com.kartbayairtwohundredtwentytwo.dao;

import java.util.List;

import com.kartbayairtwohundredtwentytwo.dao.GenericDAO;
import com.kartbayairtwohundredtwentytwo.domain.HostResponse;





public interface HostResponseDAO extends GenericDAO<HostResponse, Integer> {
  
	List<HostResponse> findAll();
	






}



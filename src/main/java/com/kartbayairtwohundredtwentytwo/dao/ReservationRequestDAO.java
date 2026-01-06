package com.kartbayairtwohundredtwentytwo.dao;

import java.util.List;

import com.kartbayairtwohundredtwentytwo.dao.GenericDAO;
import com.kartbayairtwohundredtwentytwo.domain.ReservationRequest;





public interface ReservationRequestDAO extends GenericDAO<ReservationRequest, Integer> {
  
	List<ReservationRequest> findAll();
	






}



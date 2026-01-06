package com.kartbayairtwohundredtwentytwo.dao;

import java.util.List;

import com.kartbayairtwohundredtwentytwo.dao.GenericDAO;
import com.kartbayairtwohundredtwentytwo.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}



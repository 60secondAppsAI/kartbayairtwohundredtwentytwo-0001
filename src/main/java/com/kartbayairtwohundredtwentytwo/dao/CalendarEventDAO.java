package com.kartbayairtwohundredtwentytwo.dao;

import java.util.List;

import com.kartbayairtwohundredtwentytwo.dao.GenericDAO;
import com.kartbayairtwohundredtwentytwo.domain.CalendarEvent;





public interface CalendarEventDAO extends GenericDAO<CalendarEvent, Integer> {
  
	List<CalendarEvent> findAll();
	






}



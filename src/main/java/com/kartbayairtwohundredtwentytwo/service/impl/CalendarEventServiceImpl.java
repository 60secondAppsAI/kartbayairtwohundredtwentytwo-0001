package com.kartbayairtwohundredtwentytwo.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kartbayairtwohundredtwentytwo.dao.GenericDAO;
import com.kartbayairtwohundredtwentytwo.service.GenericService;
import com.kartbayairtwohundredtwentytwo.service.impl.GenericServiceImpl;
import com.kartbayairtwohundredtwentytwo.dao.CalendarEventDAO;
import com.kartbayairtwohundredtwentytwo.domain.CalendarEvent;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventDTO;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventSearchDTO;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventPageDTO;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventConvertCriteriaDTO;
import com.kartbayairtwohundredtwentytwo.dto.common.RequestDTO;
import com.kartbayairtwohundredtwentytwo.dto.common.ResultDTO;
import com.kartbayairtwohundredtwentytwo.service.CalendarEventService;
import com.kartbayairtwohundredtwentytwo.util.ControllerUtils;





@Service
public class CalendarEventServiceImpl extends GenericServiceImpl<CalendarEvent, Integer> implements CalendarEventService {

    private final static Logger logger = LoggerFactory.getLogger(CalendarEventServiceImpl.class);

	@Autowired
	CalendarEventDAO calendarEventDao;

	


	@Override
	public GenericDAO<CalendarEvent, Integer> getDAO() {
		return (GenericDAO<CalendarEvent, Integer>) calendarEventDao;
	}
	
	public List<CalendarEvent> findAll () {
		List<CalendarEvent> calendarEvents = calendarEventDao.findAll();
		
		return calendarEvents;	
		
	}

	public ResultDTO addCalendarEvent(CalendarEventDTO calendarEventDTO, RequestDTO requestDTO) {

		CalendarEvent calendarEvent = new CalendarEvent();

		calendarEvent.setCalendarEventId(calendarEventDTO.getCalendarEventId());


		calendarEvent.setEventDate(calendarEventDTO.getEventDate());


		calendarEvent.setDescription(calendarEventDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		calendarEvent = calendarEventDao.save(calendarEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CalendarEvent> getAllCalendarEvents(Pageable pageable) {
		return calendarEventDao.findAll(pageable);
	}

	public Page<CalendarEvent> getAllCalendarEvents(Specification<CalendarEvent> spec, Pageable pageable) {
		return calendarEventDao.findAll(spec, pageable);
	}

	public ResponseEntity<CalendarEventPageDTO> getCalendarEvents(CalendarEventSearchDTO calendarEventSearchDTO) {
	
			Integer calendarEventId = calendarEventSearchDTO.getCalendarEventId(); 
   			String description = calendarEventSearchDTO.getDescription(); 
 			String sortBy = calendarEventSearchDTO.getSortBy();
			String sortOrder = calendarEventSearchDTO.getSortOrder();
			String searchQuery = calendarEventSearchDTO.getSearchQuery();
			Integer page = calendarEventSearchDTO.getPage();
			Integer size = calendarEventSearchDTO.getSize();

	        Specification<CalendarEvent> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, calendarEventId, "calendarEventId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<CalendarEvent> calendarEvents = this.getAllCalendarEvents(spec, pageable);
		
		//System.out.println(String.valueOf(calendarEvents.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(calendarEvents.getTotalPages()));
		
		List<CalendarEvent> calendarEventsList = calendarEvents.getContent();
		
		CalendarEventConvertCriteriaDTO convertCriteria = new CalendarEventConvertCriteriaDTO();
		List<CalendarEventDTO> calendarEventDTOs = this.convertCalendarEventsToCalendarEventDTOs(calendarEventsList,convertCriteria);
		
		CalendarEventPageDTO calendarEventPageDTO = new CalendarEventPageDTO();
		calendarEventPageDTO.setCalendarEvents(calendarEventDTOs);
		calendarEventPageDTO.setTotalElements(calendarEvents.getTotalElements());
		return ResponseEntity.ok(calendarEventPageDTO);
	}

	public List<CalendarEventDTO> convertCalendarEventsToCalendarEventDTOs(List<CalendarEvent> calendarEvents, CalendarEventConvertCriteriaDTO convertCriteria) {
		
		List<CalendarEventDTO> calendarEventDTOs = new ArrayList<CalendarEventDTO>();
		
		for (CalendarEvent calendarEvent : calendarEvents) {
			calendarEventDTOs.add(convertCalendarEventToCalendarEventDTO(calendarEvent,convertCriteria));
		}
		
		return calendarEventDTOs;

	}
	
	public CalendarEventDTO convertCalendarEventToCalendarEventDTO(CalendarEvent calendarEvent, CalendarEventConvertCriteriaDTO convertCriteria) {
		
		CalendarEventDTO calendarEventDTO = new CalendarEventDTO();
		
		calendarEventDTO.setCalendarEventId(calendarEvent.getCalendarEventId());

	
		calendarEventDTO.setEventDate(calendarEvent.getEventDate());

	
		calendarEventDTO.setDescription(calendarEvent.getDescription());

	

		
		return calendarEventDTO;
	}

	public ResultDTO updateCalendarEvent(CalendarEventDTO calendarEventDTO, RequestDTO requestDTO) {
		
		CalendarEvent calendarEvent = calendarEventDao.getById(calendarEventDTO.getCalendarEventId());

		calendarEvent.setCalendarEventId(ControllerUtils.setValue(calendarEvent.getCalendarEventId(), calendarEventDTO.getCalendarEventId()));

		calendarEvent.setEventDate(ControllerUtils.setValue(calendarEvent.getEventDate(), calendarEventDTO.getEventDate()));

		calendarEvent.setDescription(ControllerUtils.setValue(calendarEvent.getDescription(), calendarEventDTO.getDescription()));



        calendarEvent = calendarEventDao.save(calendarEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CalendarEventDTO getCalendarEventDTOById(Integer calendarEventId) {
	
		CalendarEvent calendarEvent = calendarEventDao.getById(calendarEventId);
			
		
		CalendarEventConvertCriteriaDTO convertCriteria = new CalendarEventConvertCriteriaDTO();
		return(this.convertCalendarEventToCalendarEventDTO(calendarEvent,convertCriteria));
	}







}

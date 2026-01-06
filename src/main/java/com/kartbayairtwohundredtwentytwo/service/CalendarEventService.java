package com.kartbayairtwohundredtwentytwo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairtwohundredtwentytwo.domain.CalendarEvent;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventDTO;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventSearchDTO;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventPageDTO;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventConvertCriteriaDTO;
import com.kartbayairtwohundredtwentytwo.service.GenericService;
import com.kartbayairtwohundredtwentytwo.dto.common.RequestDTO;
import com.kartbayairtwohundredtwentytwo.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CalendarEventService extends GenericService<CalendarEvent, Integer> {

	List<CalendarEvent> findAll();

	ResultDTO addCalendarEvent(CalendarEventDTO calendarEventDTO, RequestDTO requestDTO);

	ResultDTO updateCalendarEvent(CalendarEventDTO calendarEventDTO, RequestDTO requestDTO);

    Page<CalendarEvent> getAllCalendarEvents(Pageable pageable);

    Page<CalendarEvent> getAllCalendarEvents(Specification<CalendarEvent> spec, Pageable pageable);

	ResponseEntity<CalendarEventPageDTO> getCalendarEvents(CalendarEventSearchDTO calendarEventSearchDTO);
	
	List<CalendarEventDTO> convertCalendarEventsToCalendarEventDTOs(List<CalendarEvent> calendarEvents, CalendarEventConvertCriteriaDTO convertCriteria);

	CalendarEventDTO getCalendarEventDTOById(Integer calendarEventId);







}






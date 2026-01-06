package com.kartbayairtwohundredtwentytwo.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbayairtwohundredtwentytwo.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbayairtwohundredtwentytwo.domain.CalendarEvent;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventDTO;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventSearchDTO;
import com.kartbayairtwohundredtwentytwo.dto.CalendarEventPageDTO;
import com.kartbayairtwohundredtwentytwo.service.CalendarEventService;
import com.kartbayairtwohundredtwentytwo.dto.common.RequestDTO;
import com.kartbayairtwohundredtwentytwo.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/calendarEvent")
@RestController
public class CalendarEventController {

	private final static Logger logger = LoggerFactory.getLogger(CalendarEventController.class);

	@Autowired
	CalendarEventService calendarEventService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CalendarEvent> getAll() {

		List<CalendarEvent> calendarEvents = calendarEventService.findAll();
		
		return calendarEvents;	
	}

	@GetMapping(value = "/{calendarEventId}")
	@ResponseBody
	public CalendarEventDTO getCalendarEvent(@PathVariable Integer calendarEventId) {
		
		return (calendarEventService.getCalendarEventDTOById(calendarEventId));
	}

 	@RequestMapping(value = "/addCalendarEvent", method = RequestMethod.POST)
	public ResponseEntity<?> addCalendarEvent(@RequestBody CalendarEventDTO calendarEventDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = calendarEventService.addCalendarEvent(calendarEventDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/calendarEvents")
	public ResponseEntity<CalendarEventPageDTO> getCalendarEvents(CalendarEventSearchDTO calendarEventSearchDTO) {
 
		return calendarEventService.getCalendarEvents(calendarEventSearchDTO);
	}	

	@RequestMapping(value = "/updateCalendarEvent", method = RequestMethod.POST)
	public ResponseEntity<?> updateCalendarEvent(@RequestBody CalendarEventDTO calendarEventDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = calendarEventService.updateCalendarEvent(calendarEventDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}

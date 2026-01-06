package com.kartbayairtwohundredtwentytwo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairtwohundredtwentytwo.domain.ReservationRequest;
import com.kartbayairtwohundredtwentytwo.dto.ReservationRequestDTO;
import com.kartbayairtwohundredtwentytwo.dto.ReservationRequestSearchDTO;
import com.kartbayairtwohundredtwentytwo.dto.ReservationRequestPageDTO;
import com.kartbayairtwohundredtwentytwo.dto.ReservationRequestConvertCriteriaDTO;
import com.kartbayairtwohundredtwentytwo.service.GenericService;
import com.kartbayairtwohundredtwentytwo.dto.common.RequestDTO;
import com.kartbayairtwohundredtwentytwo.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReservationRequestService extends GenericService<ReservationRequest, Integer> {

	List<ReservationRequest> findAll();

	ResultDTO addReservationRequest(ReservationRequestDTO reservationRequestDTO, RequestDTO requestDTO);

	ResultDTO updateReservationRequest(ReservationRequestDTO reservationRequestDTO, RequestDTO requestDTO);

    Page<ReservationRequest> getAllReservationRequests(Pageable pageable);

    Page<ReservationRequest> getAllReservationRequests(Specification<ReservationRequest> spec, Pageable pageable);

	ResponseEntity<ReservationRequestPageDTO> getReservationRequests(ReservationRequestSearchDTO reservationRequestSearchDTO);
	
	List<ReservationRequestDTO> convertReservationRequestsToReservationRequestDTOs(List<ReservationRequest> reservationRequests, ReservationRequestConvertCriteriaDTO convertCriteria);

	ReservationRequestDTO getReservationRequestDTOById(Integer reservationRequestId);







}






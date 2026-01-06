package com.kartbayairtwohundredtwentytwo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairtwohundredtwentytwo.domain.ListingAmenity;
import com.kartbayairtwohundredtwentytwo.dto.ListingAmenityDTO;
import com.kartbayairtwohundredtwentytwo.dto.ListingAmenitySearchDTO;
import com.kartbayairtwohundredtwentytwo.dto.ListingAmenityPageDTO;
import com.kartbayairtwohundredtwentytwo.dto.ListingAmenityConvertCriteriaDTO;
import com.kartbayairtwohundredtwentytwo.service.GenericService;
import com.kartbayairtwohundredtwentytwo.dto.common.RequestDTO;
import com.kartbayairtwohundredtwentytwo.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ListingAmenityService extends GenericService<ListingAmenity, Integer> {

	List<ListingAmenity> findAll();

	ResultDTO addListingAmenity(ListingAmenityDTO listingAmenityDTO, RequestDTO requestDTO);

	ResultDTO updateListingAmenity(ListingAmenityDTO listingAmenityDTO, RequestDTO requestDTO);

    Page<ListingAmenity> getAllListingAmenitys(Pageable pageable);

    Page<ListingAmenity> getAllListingAmenitys(Specification<ListingAmenity> spec, Pageable pageable);

	ResponseEntity<ListingAmenityPageDTO> getListingAmenitys(ListingAmenitySearchDTO listingAmenitySearchDTO);
	
	List<ListingAmenityDTO> convertListingAmenitysToListingAmenityDTOs(List<ListingAmenity> listingAmenitys, ListingAmenityConvertCriteriaDTO convertCriteria);

	ListingAmenityDTO getListingAmenityDTOById(Integer listingAmenityId);







}






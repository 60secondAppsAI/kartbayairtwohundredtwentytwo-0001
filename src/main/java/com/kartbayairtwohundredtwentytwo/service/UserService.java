package com.kartbayairtwohundredtwentytwo.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairtwohundredtwentytwo.domain.User;
import com.kartbayairtwohundredtwentytwo.dto.UserDTO;
import com.kartbayairtwohundredtwentytwo.dto.UserSearchDTO;
import com.kartbayairtwohundredtwentytwo.dto.UserPageDTO;
import com.kartbayairtwohundredtwentytwo.dto.UserConvertCriteriaDTO;
import com.kartbayairtwohundredtwentytwo.service.GenericService;
import com.kartbayairtwohundredtwentytwo.dto.common.RequestDTO;
import com.kartbayairtwohundredtwentytwo.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface UserService extends GenericService<User, Integer> {

	List<User> findAll();

	ResultDTO addUser(UserDTO userDTO, RequestDTO requestDTO);

	ResultDTO updateUser(UserDTO userDTO, RequestDTO requestDTO);

    Page<User> getAllUsers(Pageable pageable);

    Page<User> getAllUsers(Specification<User> spec, Pageable pageable);

	ResponseEntity<UserPageDTO> getUsers(UserSearchDTO userSearchDTO);
	
	List<UserDTO> convertUsersToUserDTOs(List<User> users, UserConvertCriteriaDTO convertCriteria);

	UserDTO getUserDTOById(Integer userId);







}






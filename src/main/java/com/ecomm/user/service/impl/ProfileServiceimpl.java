package com.ecomm.user.service.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.ecomm.user.dto.ProfileDto;
import com.ecomm.user.entity.Profile;
import com.ecomm.user.exception.AppException;
import com.ecomm.user.repository.ProfileRepo;
import com.ecomm.user.service.ProfileService;

import io.swagger.v3.oas.annotations.servers.Server;

@Service
public class ProfileServiceimpl implements ProfileService {
	@Autowired
	private ProfileRepo prepo;
	@Autowired
	private ModelMapper mapper;

	@Override
	public Profile addprofile(Profile profile) {
		return prepo.save(profile);
	}

	@Override
	public void deleteprofile(Integer profileId) {
		
		prepo.findById(profileId).orElseThrow(()->new AppException("user not found", HttpStatus.NOT_FOUND));
		prepo.deleteById(profileId);

	}

	@Override
	public ProfileDto getByprofileId(Integer profileId) {
		// TODO Auto-generated method stub
		Profile p=prepo.findById(profileId).orElseThrow(()->new AppException("User not Found", HttpStatus.NOT_FOUND));
		 ProfileDto pdto=mapper.map(p, ProfileDto.class);
		return pdto;
	}

	@Override
	public ProfileDto getProfileByUserId(Integer userId) {
		// TODO Auto-generated method stub
		
		Profile p=prepo.findByUserUserId(userId).orElseThrow(()-> new  AppException("user not found", HttpStatus.NOT_FOUND));
		ProfileDto pdto= mapper.map(p, ProfileDto.class);
		return pdto;
	}

}

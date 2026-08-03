package com.ecomm.user.service;

import com.ecomm.user.dto.ProfileDto;
import com.ecomm.user.entity.Profile;

public interface ProfileService {
	
	Profile addprofile(Profile profile);
	
	//void updateProfile(Integer profileId,UpdateRequest request);
	
	void deleteprofile(Integer profileId);
	
	ProfileDto getByprofileId(Integer profileId);
	
	ProfileDto getProfileByUserId(Integer userId);
	
	
	

	
}

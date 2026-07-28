package com.ecomm.user.service;

import com.ecomm.user.dto.RoleDto;
import com.ecomm.user.entity.Role;
import com.ecomm.user.entity.RoleType;

public interface RoleService {

	Role addRole(RoleType roleName);
	
	RoleDto getRoleByRoleName(RoleType roleName);
	
}

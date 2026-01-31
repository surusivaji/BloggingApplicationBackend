package org.siva.blog.services;

import java.util.List;

import org.siva.blog.payload.UserDto;

public interface IUserService {
	
	UserDto registerNewUser(UserDto userDto);
	
	UserDto createUser(UserDto userDto);
	
	UserDto getUserById(Integer userId);
	
	List<UserDto> getAllUsers();
	
	UserDto updateUser(UserDto userDto, Integer userId);
	
	void deleteUser(Integer userId);

}

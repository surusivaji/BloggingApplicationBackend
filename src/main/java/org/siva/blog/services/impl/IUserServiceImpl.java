package org.siva.blog.services.impl;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.siva.blog.config.AppConstants;
import org.siva.blog.exceptions.ResourceNotFoundException;
import org.siva.blog.models.Role;
import org.siva.blog.models.User;
import org.siva.blog.payload.RoleDto;
import org.siva.blog.payload.UserDto;
import org.siva.blog.repositories.RoleRepository;
import org.siva.blog.repositories.UserRepository;
import org.siva.blog.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class IUserServiceImpl implements IUserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Override
	public UserDto registerNewUser(UserDto userDto) {
		User user = modelMapper.map(userDto, User.class);
		user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
		Role role = roleRepository.findById(AppConstants.ROLE_NORMAL).get();
		if (user.getRoles()==null) {
			user.setRoles(new HashSet<>());
		}
		user.getRoles().add(role);
		User newUser = userRepository.save(user);
		return modelMapper.map(newUser, UserDto.class);
	}

	@Override
	public UserDto createUser(UserDto userDto) {
		User user = dtoToUser(userDto);
		user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
		User save = userRepository.save(user);
		return userToDto(save);
	}

	@Override
	public UserDto getUserById(Integer userId) {
		User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "ID", userId));
		UserDto userDto = userToDto(user);
		return userDto;
	}
	
	@Override
	public List<UserDto> getAllUsers() {
		List<UserDto> users = userRepository.findAll().stream().map(user -> this.userToDto(user)).collect(Collectors.toList());
		return users;
	}

	@Override
	public UserDto updateUser(UserDto userDto, Integer userId) {
		User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "ID", userId));
		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setPassword(bCryptPasswordEncoder.encode(userDto.getPassword()));
		user.setAbout(userDto.getAbout());
		User save = userRepository.save(user);
		return userToDto(save);
	}

	@Override
	public void deleteUser(Integer userId) {
		User user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "ID", userId));
		userRepository.delete(user);
	}
	
	public User dtoToUser(UserDto userDto) {
		User user = modelMapper.map(userDto, User.class);
	    /*User user = new User();
	    user.setId(userDto.getId());
	    user.setName(userDto.getName());
	    user.setEmail(userDto.getEmail());
	    user.setPassword(userDto.getPassword());
	    user.setAbout(userDto.getAbout()); */
	    return user;
	}
	
	public UserDto userToDto(User user) {
		UserDto userDto = modelMapper.map(user, UserDto.class);
	    /*UserDto userDto = new UserDto();
  	    userDto.setId(user.getId());
	    userDto.setName(user.getName());
	    userDto.setEmail(user.getEmail());
	    userDto.setPassword(user.getPassword());
	    userDto.setAbout(user.getAbout()); */
	    return userDto;
	}


}

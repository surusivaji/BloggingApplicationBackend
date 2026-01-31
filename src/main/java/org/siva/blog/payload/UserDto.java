package org.siva.blog.payload;

import java.util.HashSet;
import java.util.Set;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class UserDto {
	
	private Integer id;
	
	@NotEmpty(message="Name is Required !!")
	@Size(min=4, message="Name most be more than 3 characters !!")
	private String name;
	
	@Email(message="Enter the valid email address !!")
	@NotEmpty(message="Email is Required !!")
	private String email;
	
	@NotEmpty(message="Password is required !!")
	@Size(min=4, max=20, message="Password length most 4 to 10 characters !!")
	private String password;
	
	@NotEmpty(message="About is required !!")
	private String about;
	
	private Set<RoleDto> roles = new HashSet<>();

}

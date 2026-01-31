package org.siva.blog;

import java.util.List;

import org.siva.blog.config.AppConstants;
import org.siva.blog.models.Role;
import org.siva.blog.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BlogApplication implements CommandLineRunner {
	
	@Autowired
	private RoleRepository roleRepository;

	public static void main(String[] args) {
		SpringApplication.run(BlogApplication.class, args);
		System.out.println("🌟✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨🌟");
	    System.out.println("✨                                                                           ✨");
	    System.out.println("✨  💻  TTTTT  EEEE   CCC   H   H        🖥️  BBBB   L      OOO   GGGG   📜   ✨");
        System.out.println("✨  💻    T    E     C      H   H        🖥️  B   B  L     O   O  G      📜   ✨");
	    System.out.println("✨  💻    T    EEEE  C      HHHHH        🖥️  BBBB   L     O   O  G  GG  📜   ✨");
	    System.out.println("✨  💻    T    E     C      H   H        🖥️  B   B  L     O   O  G   G  📜   ✨");
	    System.out.println("✨  💻    T    EEEE   CCC   H   H        🖥️  BBBB   LLLL   OOO   GGGG   📜   ✨");
	    System.out.println("✨                                                                           ✨");
	    System.out.println("🌟✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨🌟");
	    
	}
	
	@Override
	public void run(String... args) throws Exception {
		saveRoles();
	} 
	
	public void saveRoles() {
		try {			
			Role role1 = new Role();
			role1.setId(AppConstants.ROLE_ADMIN);
			role1.setName("ROLE_ADMIN");
			
			Role role2 = new Role();
			role2.setId(AppConstants.ROLE_NORMAL);
			role2.setName("ROLE_NORMAL");
			
			List<Role> roles = List.of(role1, role2);
			List<Role> result = roleRepository.saveAll(roles);
			result.forEach(role -> System.out.println(role.getName()));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	

}

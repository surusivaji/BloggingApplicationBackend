package org.siva.blog.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfiguration {
	
	@Bean
	public ModelMapper getModelMapperObject() {
		return new ModelMapper();
	}

}

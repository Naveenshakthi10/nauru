package com.nauru.vehicle.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;


@Configuration
public class WebMvcConfig extends WebMvcConfigurerAdapter {
	
	

	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
		return bCryptPasswordEncoder;
	}
	
	@Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
	
        registry.addResourceHandler("/resources/static/images/**").addResourceLocations("/resources/static/images/");
        registry
	      .addResourceHandler("/sign/**")
	      .addResourceLocations("file:"+MediaPath.SignaturePath);
        registry
	      .addResourceHandler("/media/**")
	      .addResourceLocations("file:"+MediaPath.PDfPath);
        registry
	      .addResourceHandler("/receipt/**")
	      .addResourceLocations("file:"+MediaPath.ReceiptPath);
	}
	
	


}


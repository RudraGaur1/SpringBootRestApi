package com.rudra.springboot2;

import java.util.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.http.converter.HttpMessageConverter;

@SpringBootApplication
public class JtcAppConfig implements WebMvcConfigurer{

	public void configureMessageConverters(List<HttpMessageConverter<?>> messageConverters){
		System.out.println("ServerSide Msg Converter*******");
		for(HttpMessageConverter<?> myconverter:messageConverters) {
			System.out.println(myconverter);
		}
		
	}
}

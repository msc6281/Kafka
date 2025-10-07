package com.cloud.function;

import java.util.function.Function;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FunctionClass {

	@Bean
	public Function<String,String>uppercase(){
		return val -> val.toUpperCase();
	}
}

package com.sai.AppConfig;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@ComponentScan(basePackages = "com.sai")
@Configuration
public class AppConfig 
{
	public AppConfig()
	{
		System.out.println("AppConfig.AppConfig() :: 0 - param constructor");
	}
}

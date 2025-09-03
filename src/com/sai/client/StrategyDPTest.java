package com.sai.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.AppConfig.AppConfig;
import com.sai.sbean.Flipkart;

public class StrategyDPTest
{
	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext ctx = 
				new AnnotationConfigApplicationContext(AppConfig.class);
		
		Flipkart flkrt=ctx.getBean("flipkart",Flipkart.class);
			
		String msg =flkrt.shooping(new String[] {"shirt,pant,cap"}, new double[] {1200.0,5000.0,500.0});
		System.out.println(msg);
		ctx.close();
	}
			
			
}

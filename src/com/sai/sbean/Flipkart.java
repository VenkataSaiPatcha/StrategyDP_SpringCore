package com.sai.sbean;

import java.util.Arrays;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("flipkart")
public class Flipkart 
{
	@Autowired
	//@Qualifier("bDart")
	private ICourier courier;
	public Flipkart()
	{
		System.out.println("Flipkart.Flipkart() : 0 - param constructor");
	}
	public String shooping(String iteams[], double prices[])
	{
		System.out.println("Flipkart.shooping()");
		// calculation of bill amounrt
		double billAmount = 0.0;
		for(double price:prices)
		{
			billAmount = billAmount+price;
		}
		// generated order id manually
		int orderId =new Random().nextInt(1000);
		// deliver the order using courier
		String message = courier.deliver(orderId);
		return Arrays.toString(iteams)+" are shopped having bill amount ::"+billAmount+" --"+message;
	}
}

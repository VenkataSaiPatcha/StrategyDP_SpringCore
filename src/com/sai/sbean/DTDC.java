package com.sai.sbean;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
//Dependency class 2
//@Component("dtdc")
@Component("courier")
//@Primary
@Lazy(true)
public final class DTDC implements ICourier
{
	public DTDC()
	{
		System.out.println("DTDC.DTDC() : 0 - param constructor");
	}
	@Override
	public String deliver(int oID) 
	{
		return "DTDC courier is ready to deliver "+oID+" order number products";
	}
}

package com.sai.sbean;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
// Dependency class 1
@Component("bDart")
@Lazy(true)
public final class BlueDart implements ICourier
{
	
	public BlueDart()
	{
		System.out.println("BlueDart.BlueDart() : 0 - param constructor");
	}
	
@Override
public String deliver(int oID)
{
	return "BlueDart courier is ready to deliver :"+oID+" order number products";
}
}

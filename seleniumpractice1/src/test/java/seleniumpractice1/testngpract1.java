package seleniumpractice1;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class testngpract1 {
	
	@BeforeMethod
	void m3()
	{
		System.out.println("This is before method");
	}
	
	@Test
	void m1()
	{
		System.out.println("This is Actual test m1");
	}

}

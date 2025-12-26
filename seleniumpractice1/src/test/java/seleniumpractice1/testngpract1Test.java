package seleniumpractice1;

import org.testng.annotations.Test;

import org.testng.annotations.*;


public class testngpract1Test {
	@AfterMethod
	void m2()
	{
		System.out.println("This is After method");
	}
	
		
		
		@Test
		void m4()
		{
			System.out.println("This is Actual test m4");
		}
		

		

	

  
}

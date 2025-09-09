package Testngpackage;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day2testng {

	
		@Test(groups={"Smoke"})
	
		public void day2loan() 
		{
		System.out.println("bye");

	}
	@BeforeTest
	public void prerequisite()	
	{
		System.out.println("i will execute first");
	}

}

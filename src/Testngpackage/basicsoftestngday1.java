package Testngpackage;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class basicsoftestngday1 {
	
	
	@AfterSuite
	public void bf()
	{
		System.out.println("I am number last");
	}
	@AfterTest
	public void prerequisite()	
	{
		System.out.println("i will execute last");
	}

@Test
	public void Demo() {
		System.out.println("HEllo");
}
		
		@Test
		public void SecondTest() {
			System.out.println("hai");
		}
			
		

	

}


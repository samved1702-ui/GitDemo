package Testngpackage;

import org.testng.annotations.AfterClass;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class day3 {
	
	
	@BeforeClass
	public void beforeclass()
	{
		System.out.println("execute before methods in class");
	}
	@Parameters({"URL"})
	@Test
		public void weblogin(String urlname) 
	{
		System.out.println("weblogincar");
		System.out.println("urlname");

	}
	@Test
	public void mobilelogin() {
	System.out.println("mobilelogincar");

}
	@BeforeMethod 
	public void beforeevery()
	{
		System.out.println("I will execute before every method in day 3 ");
	}
	
	@AfterClass
	public void afteclass()
	{
		System.out.println("execute after methods in class");
	}
	@AfterMethod 
	public void afterevery()
	{
		System.out.println("I will execute after every method in day 3 ");
	}
	@Test(enabled=false)
	public void mobileloginsignin() {
	System.out.println("mobilelogincarsignin");

}
	@BeforeSuite
	public void bf()
	{
		System.out.println("I am number 1");
	}
	@Test(timeOut=4000)
	public void mobileloginsignout() {
	System.out.println("mobilelogincarsignout");

}
	
	@Test(dependsOnMethods={"weblogin","mobilelogin"})
	public void loginapi() {
	System.out.println("loginapicar");

}

}


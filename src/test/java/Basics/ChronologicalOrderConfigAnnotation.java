package Basics;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class ChronologicalOrderConfigAnnotation {
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("beforeSuite");
		
	}
	@BeforeTest
public void beforeTest() {
		System.out.println("beforeTest");
		
	}
	@BeforeClass
	
public void beforeClass() {
	System.out.println("beforeClass");
	
}
	@BeforeMethod
public void beforeMethod() {
	System.out.println("beforeMethod");
	
}
	
	@Test
public void Test() {
	System.out.println("Test");
	
}
	@Test
	public void Test1() {
		System.out.println("Test1");
		
	}
	@Test
	public void Test2() {
		System.out.println("Test2");
		
	}
	@Test
	public void Test3() {
		System.out.println("Test3");
		
	}
	@AfterMethod
public void afterMathod() {
	System.out.println("afterMethod");
	
}
	@AfterClass
public void afterClass() {
	System.out.println("afterClass");
	
}
	@AfterTest
public void afterTest() {
	System.out.println("afterTest");
	
}
	
		
	
	@AfterSuite
public void afterSuite() {
	System.out.println("afterSuite");
	
}



}

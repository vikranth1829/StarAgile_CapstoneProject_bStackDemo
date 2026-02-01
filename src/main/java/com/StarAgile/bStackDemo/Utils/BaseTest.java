package com.StarAgile.bStackDemo.Utils;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

@Listeners(ExtentReportListeners.class)
public class BaseTest {
		
	@BeforeClass
	public void setup()
	{
		ConfigReader config = ConfigReader.getInstace();
		WebDriverFactory.InitializeDriver(null);
		//WebDriverFactory.getDriver().get("https://bstackdemo.com/signin");
	}
	
	  @BeforeMethod
	    public void openHome() {
	        WebDriverFactory.getDriver().get("https://bstackdemo.com/signin");
	    }
	
	@AfterClass
	public void tearDown()
	{
		WebDriverFactory.quitDriver();
	}

}

package com.StarAgile.bStackDemo.Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverFactory {

	private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	
	public static WebDriver InitializeDriver(String browser)
	{
		if(browser==null) 
		{
			browser="chrome";
		}
		
		switch(browser.toLowerCase())
		{
		case "chrome":
			WebDriverManager.chromedriver().setup();
			tlDriver.set(new ChromeDriver());
			break;
			
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			tlDriver.set(new FirefoxDriver());
			break;
			
		case "edge":
			WebDriverManager.edgedriver().setup();
			tlDriver.set(new EdgeDriver());
			break;
		
		default :
			throw new IllegalArgumentException("UnSupported Browser : "+browser);
		}
		
		getDriver().manage().window().maximize();
		return getDriver();
	}
	
	 public static WebDriver getDriver() 
	 	{
	        return tlDriver.get();
	    }

	    public static void quitDriver() 
	    {
	        if (tlDriver.get() != null)
	        {
	            tlDriver.get().quit();
	            tlDriver.remove();
	        }
	    }
}

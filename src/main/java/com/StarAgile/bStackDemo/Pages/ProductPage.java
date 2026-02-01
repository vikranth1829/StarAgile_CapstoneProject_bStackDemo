package com.StarAgile.bStackDemo.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.StarAgile.bStackDemo.Utils.WaitUtil;
import com.StarAgile.bStackDemo.Utils.WebDriverFactory;

public class ProductPage {
	
	WebDriver driver = WebDriverFactory.getDriver();
	
	By loggedusername = By.cssSelector("span.username");
	String addToCartButton ="//div[contains(@class,'shelf-item')]"+ 
			"[.//p[@class='shelf-item__title' and normalize-space()='%s']]"+
			"//div[@class='shelf-item__buy-btn' and normalize-space()='Add to cart']";
	
	public void verifysuccesfullLogin(String userName)
	{
		WebElement profilename = WaitUtil.waitVisibility(driver, loggedusername, 10);
		Assert.assertEquals(profilename.getText().trim(),userName,"User Not Logged in Successfully");
	}
	
	public void clickAddToCartButton(String productName)
	{
		String dynamicXPath = String.format(addToCartButton, productName);
		By addToCartButton = By.xpath(dynamicXPath);
		WaitUtil.waitClickable(driver, addToCartButton, 10).click();;
	}

}

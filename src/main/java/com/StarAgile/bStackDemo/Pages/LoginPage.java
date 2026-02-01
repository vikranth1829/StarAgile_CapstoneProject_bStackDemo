package com.StarAgile.bStackDemo.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.StarAgile.bStackDemo.Utils.WaitUtil;
import com.StarAgile.bStackDemo.Utils.WebDriverFactory;

public class LoginPage {

WebDriver driver = WebDriverFactory.getDriver();
	
    By signinbutton = By.id("signin");
 
    By usernameInput = By.xpath("//input[@id='react-select-2-input']");
    By passwordInput = By.xpath("//input[@id='react-select-3-input']");

	By usernamedropdown = By.cssSelector("#username > div > div.css-1hwfws3 > div.css-1wa3eu0-placeholder"); //div[@id='username']
	By passworddropdown = By.cssSelector("#password > div > div.css-1hwfws3 > div.css-1wa3eu0-placeholder"); //div[@id='password']
	By loginbutton = By.xpath("//*[@id='login-btn']");
	By invalidusermsg = By.xpath("//h3[text()='Invalid Username']");
	By invalidpassmsg = By.xpath("//h3[text()='Invalid Password']");
	String usernameselect = "//div[contains(@class,'option') and normalize-space(text())='%s']";
	String passwordselect = "//div[contains(@class,'option') and normalize-space(text())='%s']";
	By logoutbutton = By.xpath("//*[@id=\"signin\"]");
	public void clicksigninbutton()
	{
		WaitUtil.waitClickable(driver, signinbutton, 10).click();
	}
	
	public void enterUserName(String userName)
	{
		WaitUtil.waitVisibility(driver, usernamedropdown, 10).click();
		
		WaitUtil.waitClickable(driver, usernameInput, 10).sendKeys(userName+Keys.ENTER);
	}
	
	public void enterPassword(String passWord)
	{
		WaitUtil.waitVisibility(driver, passworddropdown, 10).click();
		WaitUtil.waitClickable(driver, passwordInput, 10).sendKeys(passWord+Keys.ENTER);
	}
	
	public void clickLoginButton()
	{
		WaitUtil.waitClickable(driver, loginbutton, 10).click();
	}
	
	public void verifyInvalidUserName()
	{
		String errormsg = WaitUtil.waitVisibility(driver, invalidusermsg, 10).getText();
		Assert.assertTrue(errormsg.contains("Invalid Username"),"Invalid Username error msg Mismatch");
	}
	
	public void verifyInvalidPassword()
	{
		String errormsg = WaitUtil.waitVisibility(driver, invalidpassmsg, 10).getText();
		Assert.assertTrue(errormsg.contains("Invalid Password"),"Invalid Password error msg Mismatch");
	}
	
	public void clicklogoutbutton()
	{
		WaitUtil.waitClickable(driver, logoutbutton, 10).click();
	}
}

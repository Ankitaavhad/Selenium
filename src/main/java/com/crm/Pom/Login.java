package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login
{	
	
	@FindBy(xpath="//h5[text()='Login']")
	private WebElement login;
	
	@FindBy(name="username")
	private WebElement username;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement submit;
	
	@FindBy(xpath="//img[@alt='company-branding']")
	private WebElement logo;
	
	@FindBy(xpath="//div[@class='orangehrm-login-forgot']")
	private WebElement forgot_pass;
	
	@FindBy(xpath="//a[text()='OrangeHRM, Inc']")
	private WebElement name;
	
	@FindBy(xpath="//a[contains(@href,'linkedin')]")
	private WebElement linkedin;
	
	@FindBy(xpath="//a[contains(@href,'facebook')]")
	private WebElement facebook;
	
	@FindBy(xpath="//a[contains(@href,'twitter')]")
	private WebElement twitter;
	
	@FindBy(xpath="//a[contains(@href,'youtube')]")
	private WebElement youtube;
	
	
	public Login(WebDriver driver) 
	{
		PageFactory.initElements(driver,this);
	}
	
	public void logo()
	{
		login.isDisplayed();
	}
	
	public WebElement username()
	{
		return username;
	}
	
	public void username(String data)
	{
		username.sendKeys(data);
	}
	public void password(String data)
	{
		password.sendKeys(data);
	}
	public void submit1()
	{
		submit.click();
	}
	public void logo1()
	{
		logo.isDisplayed();
	}
	public void forgot_pass1(String data)
	{
		forgot_pass.isDisplayed();
	}
	public void name1()
	{
		name.isDisplayed();
	}
	public void linkedin1()
	{
		if(linkedin.isDisplayed())
			linkedin.click();
	}
	public void facebook1()
	{
		if(facebook.isDisplayed())
			facebook.click();
	}
	public void twitter1()
	{
		if(twitter.isDisplayed())
			twitter.click();
	}
	public void youtube1()
	{
		if(youtube.isDisplayed())
			youtube.click();
	}
	
	
}
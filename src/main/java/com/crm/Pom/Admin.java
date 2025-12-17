
	package com.crm.Pom;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class Admin {
		@FindBy(xpath="//span[contains(text(),'User Management')]")
		private WebElement usermanagement;
		
		@FindBy(xpath="//span[contains(text(),'Job ')]")
		private WebElement job;
		
		@FindBy(xpath="//span[contains(text(),'Organization ')]")
		private WebElement organization;
		
		@FindBy(xpath="//span[contains(text(),'Qualifications ')]")
		private WebElement qualification;
		
		@FindBy(xpath="//a[text()='Nationalities']")
		private WebElement nationalities;
		
		@FindBy(xpath="//a[text()='Corporate Branding']")
		private WebElement corpbranding;
		
		@FindBy(xpath="//span[text()='Configuration ']")
		private WebElement configuration;
		
		@FindBy(css=".oxd-icon.bi-question-lg")
		private WebElement questionmark;
		
		@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
		private WebElement username1;
		
		@FindBy(xpath="(//div[@class='oxd-select-text-input'])[1]")
		private WebElement userrole1;
		
		
		public Admin(WebDriver driver)
		{
			PageFactory.initElements(driver,this);
		}
		
		public void usermanagement1()
		{
			usermanagement.click();
		}
		public void job2()
		{
			job.click();
		}
		public void organization2()
		{
			organization.click();
		}
		public void qualification2()
		{
			qualification.click();
		}
		public void nationalities2()
		{
			nationalities.click();
		}
		public void corpbranding2()
		{
			corpbranding.click();
		}
		public void configuration2()
		{
			configuration.click();
		}
		public void questionmark2()
		{
			questionmark.click();
		}
		public void username(String data)
		{
			username1.sendKeys(data);
		}
		public void userrole()
		{
			userrole1.click();
		}


	}




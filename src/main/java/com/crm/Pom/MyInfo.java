package com.crm.Pom;



	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class MyInfo {
		@FindBy(xpath="//a[text()='Personal Details']")
		private WebElement personaldetails;
		
		@FindBy(xpath="//a[text()='Contact Details']")
		private WebElement contactdetails;
		
		@FindBy(xpath="//a[text()='Emergency Contacts']")
		private WebElement emergency;
		
		@FindBy(xpath="//a[text()='Dependents']")
		private WebElement dependents;
		
		@FindBy(xpath="//a[text()='Immigration']")
		private WebElement immigration;
		
		@FindBy(xpath="//a[text()='Job']")
		private WebElement job;
		
		@FindBy(xpath="//a[text()='Salary']")
		private WebElement salary;
		
		@FindBy(xpath="//a[text()='Report-to']")
		private WebElement reportto;
		
		@FindBy(xpath="//a[text()='Qualifications']")
		private WebElement qualification;
		
		@FindBy(xpath="//a[text()='Memberships']")
		private WebElement membership;
		
		public MyInfo(WebDriver driver) 
		{
			PageFactory.initElements(driver,this);
		}
		
		public void personaldetails()
		{
			personaldetails.click();
		}
		public void contactdetails1()
		{
			contactdetails.click();
		}
		public void emergency1()
		{
			emergency.click();
		}
		public void dependents1()
		{
			dependents.click();
		}
		public void immigration1()
		{
			immigration.click();
		}
		public void job()
		{
			job.click();
		}
		public void salary1()
		{
			salary.click();
		}
		public void reportTo1()
		{
			reportto.click();
		}
		public void qualification1()
		{
			qualification.click();
		}
		public void membership1()
		{
			membership.click();
		}
		
		
	}




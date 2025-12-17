package com.crm.Pom;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class Leave {
		@FindBy(xpath="//a[text()='Apply']")
		private WebElement apply;
		
		@FindBy(xpath="//a[text()='My Leave']")
		private WebElement myleave;
		
		@FindBy(xpath="//span[text()='Entitlements '] ")
		private WebElement entitlements;
		
		@FindBy(xpath="//span[text()='Reports '] ")
		private WebElement reports;
		
		@FindBy(xpath="//span[text()='Configure '] ")
		private WebElement configure;
		
		@FindBy(xpath="(//a[@class='oxd-topbar-body-nav-tab-item'])[3]")
		private WebElement leavelist;
		
		@FindBy(xpath="(//a[@class='oxd-topbar-body-nav-tab-item'])[4]")
		private WebElement assignleave;
		
		@FindBy(css=".oxd-icon.bi-question-lg")
		private WebElement icon;
		
		@FindBy(xpath="//input[@placeholder='Type for hints...']")
		private WebElement employee2;
		
		@FindBy(xpath="(//div[@class='oxd-select-text-input'])[1]")
		private WebElement status1;
		
		public Leave(WebDriver driver)
		{
			PageFactory.initElements(driver,this);
		}
		
		public void apply1()
		{
			apply.click();
		}
		public void myleave1()
		{
			myleave.click();
		}
		public void entitlements1()
		{
			entitlements.click();
		}
		public void reports1()
		{
			reports.click();
		}
		public void configure1()
		{
			configure.click();
		}
		public void leavelist1()
		{
			leavelist.click();
		}
		public void assignleave1()
		{
			assignleave.click();
		}
		public void icon1()
		{
			icon.click();
		}
		

}




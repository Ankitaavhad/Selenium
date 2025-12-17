package com.crm.Pom;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class HomePage {
		
		@FindBy(xpath="//input[@placeholder='Search']")
		private WebElement search;
		
		@FindBy(xpath="//span[text()='Admin']")
		private WebElement admin;
		
		@FindBy(xpath="//span[text()='PIM']")
		private WebElement pim;
		
		@FindBy(xpath="//span[text()='Leave']")
		private WebElement leave;
		
		@FindBy(xpath="//span[text()='Time']")
		private WebElement time;
		
		@FindBy(xpath="//span[text()='Recruitment']")
		private WebElement recruitment;
		
		@FindBy(xpath="//span[text()='My Info']")
		private WebElement myInfo;
		
		@FindBy(xpath="//span[text()='Performance']")
		private WebElement performance;
		
		@FindBy(xpath="//span[text()='Directory']")
		private WebElement directory;
		
		@FindBy(xpath="//span[text()='Maintenance']")
		private WebElement maintenance;
		
		@FindBy(xpath="//span[text()='Claim']")
		private WebElement claim;
		
		@FindBy(xpath="//span[text()='Buzz']")
		private WebElement buzz;
		
		public HomePage(WebDriver driver)
		{
			PageFactory.initElements(driver,this);
		}
		
		public void Search(String data)
		{
			search.sendKeys(data);
		}
		public void Admin1()
		{
			admin.click();
		}
		public void PIM1()
		{
			pim.click();
		}
		public void Leave1()
		{
			leave.click();
		}
		public void Time1()
		{
			time.click();
		}
		public void Recruitment1()
		{
			recruitment.click();
		}
		public void MyInfo1()
		{
			myInfo.click();
		}
		public void Performance1()
		{
			performance.click();
		}
		public void Directory1()
		{
			directory.click();
		}
		public void Maintenance1()
		{
			maintenance.click();
		}
		public void Claim1()
		{
			claim.click();
		}
		public void Buzz1()
		{
			buzz.click();
		}
		

}




package functionalTesting;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import com.crm.Baseclass.BaseClassLogin;
import com.crm.Fileutility.ReadFromExcel;
import com.crm.Pom.Login;


public class LoginTest extends BaseClassLogin{
	
	@Test
	public void tc_001()
	{
		Login log=new Login(driver);
		boolean output=log.username().isEnabled();
		assertTrue(output,"username is disabled and defect is found");
	}
	
	@Test
	public void tc_002() throws EncryptedDocumentException, IOException
	{
		String wrongUser=ReadFromExcel.readExcel(1, 1, "Login");
		String wrongPass=ReadFromExcel.readExcel(1, 2, "Login");
		Login log=new Login(driver);
		log.username(wrongUser);
		log.password(wrongPass);
		List<WebElement> errorBox=driver.findElements(By.xpath("//p[contains(@class,'oxd-text oxd-text--p oxd-alert-content-text')]"));
		System.out.println(errorBox.isEmpty());
		assertFalse(errorBox.isEmpty(),"login is successfull defect is found");
		
	}
	
	

}

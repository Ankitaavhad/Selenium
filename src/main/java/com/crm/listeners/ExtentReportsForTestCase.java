package com.crm.listeners;
    import java.time.LocalDateTime;

	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.testng.ITestContext;
	import org.testng.ITestListener;
	import org.testng.ITestResult;
	import org.testng.Reporter;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.Status;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	import com.aventstack.extentreports.reporter.configuration.Theme;
	
import com.crm.Baseclass.BaseClassLogin;
	public class ExtentReportsForTestCase  extends BaseClassLogin implements ITestListener {
        public static ExtentSparkReporter spark=null;
		public static ExtentReports report=null;
		public static ExtentTest test=null;
		@Override
		public void onFinish(ITestContext context) {
			report.flush();
		}
		@Override
		public void onStart(ITestContext context) {
			Reporter.log("onStart",true);
			spark=new ExtentSparkReporter(".\\src\\test\\resources\\Report\\Loginreport.html");
			//configure
			spark.config().setDocumentTitle("OrangeHRM");
			spark.config().setReportName("Laxmi");
			spark.config().setTheme(Theme.STANDARD);
			//ExtentReport
		     report=new ExtentReports();
			//set system configuration
			report.setSystemInfo("System brand", "DELL");
			report.setSystemInfo("OS", "window-11");
			report.setSystemInfo("Browser", "Chrome_101");
			//attach spark to report
			report.attachReporter(spark);
		}

		@Override
		public void onTestFailure(ITestResult result) {
			String date=LocalDateTime.now().toString().replace(":", "-");
			String name=result.getMethod().getMethodName();
			String DynamicName=date+name;
			try {
				Thread.sleep(1000);
			} catch (Exception e) {
				e.printStackTrace();
			}
			Reporter.log(name+" "+"onTestFailure",true);
			TakesScreenshot ts=(TakesScreenshot) driver;
			String from=ts.getScreenshotAs(OutputType.BASE64);
			test.addScreenCaptureFromBase64String(from);
			test.log(Status.FAIL, name+"is fail");
			}

		@Override
		public void onTestSkipped(ITestResult result) {
			String name=result.getMethod().getMethodName();
			Reporter.log(name+"is onTestSkippedt",true);
			test.log(Status.SKIP,name+"is skip");
			
		}

		@Override
		public void onTestStart(ITestResult result) {
			String name=result.getMethod().getMethodName();
			Reporter.log(name+"is onTestStart",true);
			test=report.createTest(name);
		}

		@Override
		public void onTestSuccess(ITestResult result) {
			String name=result.getMethod().getMethodName();
			Reporter.log(name+"is onTestSuccess",true);
			test.log(Status.PASS,name+"is pass");
		}
		
		
		
	}

package TestReport;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class FinalReport {
	
	public static ExtentSparkReporter Reporter;

	public static ExtentReports extent;
	
	public static ExtentTest test;

	@BeforeSuite
	public void config() {
		
		String folderPath = System.getProperty("user.dir") + "/MavenProject/src/test/resources";

		Reporter = new ExtentSparkReporter(folderPath);
		
		Reporter.config().setReportName("Ethic Application Testing Results");
		
		Reporter.config().setDocumentTitle("Testing Results");
		
		extent = new ExtentReports();
		
		extent.attachReporter(Reporter);	
	}
	
	
	
	@AfterSuite()
	public void finalDemo() {
	
		extent.flush();
	
	}

}




package testPkg;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import basePkg.BaseClass;
import pagepkg.Login;
import utilpkg.Excelutils;

public class LoginTest extends BaseClass {
		@Test
		public void verifyLoginWithValidCred() throws InterruptedException, IOException {
			test=extent.createTest("login validation");
			Login p2 =new Login(driver);
			String x2="C:\\Users\\HP\\Downloads\\demoblaze.xlsx";
			String Sheet="Sheet1";
			int rowCount =Excelutils.getRowCount(x2, Sheet); // e.g. 4
			System.out.println("rowcount = "+rowCount);
			for (int i = 1; i <= rowCount; i++) {
				p2.clickbutton0();
				Thread.sleep(2000);
				//int cellCount1 = Excelutilss.getCellCount(x2, Sheet, i); // 2
				//System.out.println("Cell Count = " + cellCount1);
				// Ensure j starts at 0 and loops until cellCount to prevent index out of bounds.
				//	for (int j = 0; j < cellCount1; j += 2) {  // Each row should have pairs of values (username, password)
				String userName = Excelutils.getCellValue(x2, Sheet, i, 0);
				System.out.println("User Name = " + userName);
				String pwd = Excelutils.getCellValue(x2, Sheet, i, 1);
				System.out.println("Password = " + pwd);
				// Pass the username and password to the method
				String exp=Excelutils.getCellValue(x2, Sheet, i, 2);
				
				p2.setvalues(userName, pwd);
				// Click the login button to submit the data
				Thread.sleep(2000);
				p2.clickbutton();
				Thread.sleep(2000);
				p2.Alerthandle();
				Thread.sleep(2000);
				p2.close();
				Thread.sleep(2000);
				p2.refre();
				Thread.sleep(2000);
				/*String act_title=driver.getCurrentUrl();
					String exp_title="https://www.saucedemo.com/inventory.html";
					if(act_title.equalsIgnoreCase(exp_title)) {
						System.out.println("pass");
					}else {
						System.out.println("fail");
					}
					Thread.sleep(2000);

					driver.get("https://www.saucedemo.com/");*/
				String currentUrl = driver.getCurrentUrl();

				if (currentUrl.equals("https://www.demoblaze.com/")) {
					if (exp.equalsIgnoreCase("pass")) {
						System.out.println("Login Passed");
						test.log(Status.PASS, "Login successful for user: " + userName);
						Thread.sleep(1000);
					} else {
						System.out.println("Login should have failed but passed");
						test.log(Status.FAIL, "Unexpected pass for user: " + userName);
						String screenshotPath = screenshotMethod(driver, "login_fail_" + userName);
						test.addScreenCaptureFromPath(screenshotPath);
					}
					Thread.sleep(1000);
					driver.get(url);

				} else {
					WebElement msg = p2.error_msg();
					if (msg.isDisplayed() && exp.equalsIgnoreCase("fail")) {
						System.out.println("Login failed as expected");
						test.log(Status.PASS, "Login failed correctly for user: " + userName);
					} else {
						System.out.println("Login failed unexpectedly");
						test.log(Status.FAIL, "Unexpected failure for user: " + userName);
						String screenshotPath = screenshotMethod(driver, "login_fail_" + userName);
						test.addScreenCaptureFromPath(screenshotPath);
					}
					driver.get(url);
				}
			}
		}
	}


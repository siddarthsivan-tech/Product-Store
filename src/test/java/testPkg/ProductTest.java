package testPkg;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import basePkg.BaseClass;
import pagepkg.Login;
import pagepkg.Product;

public class ProductTest extends BaseClass {
	Login lp;
	Product pdtpg;
	@Test
	public void verify_Login() throws InterruptedException {
		lp=new Login(driver);
		//lp.clickbutton0();
		//Thread.sleep(2000);
		//lp.setvalues("Shaw","12345678");
		//lp.clickbutton();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[1]/div/div/h4/a")).click();
		Thread.sleep(2000);
		//pdtpg.palert();
		//Thread.sleep(2000);
	}

@Test
public void verify_Product_Names() throws InterruptedException {
	
	pdtpg=new Product(driver);
	Thread.sleep(2000);
	pdtpg.print_Pdtname();
	
}
}


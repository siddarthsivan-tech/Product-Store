package pagepkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import basePkg.BaseClass;

public class Login extends BaseClass {
	WebDriver driver;
	@FindBy(id="login2") WebElement loginbtn1;
	@FindBy(id="loginusername") WebElement username;
	@FindBy(id="loginpassword") WebElement pass ;
	@FindBy(xpath="//*[@id=\"logInModal\"]/div/div/div[3]/button[2]") WebElement loginbtn2;
	@FindBy(xpath="//*[@id=\"logInModal\"]/div/div/div[3]/button[1]") WebElement closebtn;
	@FindBy(xpath = "//*[@id=\"login_button_container\"]/div/form/div[3]")WebElement err;
	public Login(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	//action
	public void clickbutton0() {
		loginbtn1.click();
	}
	public void setvalues(String uname,String pwd) {

		username.sendKeys(uname);
		pass.sendKeys(pwd);
	}
	public void clickbutton() {
		loginbtn2.click();
	}
		public void Alerthandle() throws InterruptedException {
			Alert a=driver.switchTo().alert();
			a.accept();
			Thread.sleep(2000);
			
	}
		public void close() throws InterruptedException {
			closebtn.click();
			Thread.sleep(2000);
		}
		public void refre() throws InterruptedException {
		driver.navigate().refresh();
		Thread.sleep(2000);
		}

	public WebElement error_msg() {
		return err;
	}
	

}

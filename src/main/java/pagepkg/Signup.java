package pagepkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import basePkg.BaseClass;

public class Signup extends BaseClass {
@FindBy(id=("signin2"))WebElement signup;
@FindBy(id=("sign-username"))WebElement username;
@FindBy(id=("sign-password"))WebElement password;
@FindBy(xpath=("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]"))WebElement sbtn;
public Signup(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void clickSignup() {
	signup.click();
}
public void setvalues() {
	username.sendKeys("Lala");
	password.sendKeys("4567");
}
public void clickSignupbtn() throws InterruptedException {
	sbtn.click();
	Thread.sleep(2000);
	Alert a=driver.switchTo().alert();
	a.accept();
}
}

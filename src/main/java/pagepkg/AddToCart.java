package pagepkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import basePkg.BaseClass;

public class AddToCart extends BaseClass{
	@FindBy(xpath ="//*[@id=\"tbodyid\"]/div[2]/div/a") WebElement addtocart;
	@FindBy(xpath ="//*[@id=\"tbodyid\"]/div[1]/div/div/h4/a") WebElement product;
	@FindBy(id ="cartur") WebElement cart;
	
	public AddToCart(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void clickbutton() throws InterruptedException {
		product.click();
		Thread.sleep(2000);
		addtocart.click();
	}
	public void alert() {
		Alert a=driver.switchTo().alert();
		a.accept();
	}
		public void finalcart() {
			
		cart.click();
	
	}
}

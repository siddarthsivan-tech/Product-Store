package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import basePkg.BaseClass;

public class Purchase extends BaseClass {
	@FindBy(xpath="/html/body/div[10]/div[7]/div/button") WebElement ok;
	@FindBy(xpath ="//*[@id=\"page-wrapper\"]/div/div[2]/button") WebElement placeorder;
	 @FindBy(id="name") WebElement name;
	 @FindBy(id="country")WebElement country;
	 @FindBy(id="city")WebElement city;
	@FindBy(id="card")WebElement card;
	@FindBy(id="month")WebElement month;
	@FindBy(id="year")WebElement year;
	@FindBy(xpath="//*[@id=\"orderModal\"]/div/div/div[3]/button[2]")WebElement purchase;
	public Purchase(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void  purchasebtn() throws InterruptedException {
		placeorder.click();
		Thread.sleep(2000);
		name.sendKeys("Arun");
		country.sendKeys("india");
		city.sendKeys("chala market");
		card.sendKeys("35465678886");
		month.sendKeys("feb");
		year.sendKeys("1999");
		purchase.click();
		ok.click();
	}
}

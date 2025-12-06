package pagepkg;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import basePkg.BaseClass;

public class Product extends BaseClass {
	@FindBy (id = "more-information") WebElement products;

	public Product(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	public void print_Pdtname() {
	
		System.out.println(products.getText());
		}
	}


package testPkg;

import org.testng.annotations.Test;

import basePkg.BaseClass;
import pagepkg.AddToCart;

public class AddToCartTest extends BaseClass {
AddToCart ATC;
@Test
public void verifyAddToCart() throws InterruptedException {
	ATC=new AddToCart(driver);
	Thread.sleep(2000);
	ATC.clickbutton();
	Thread.sleep(2000);
	ATC.alert();
	Thread.sleep(2000);
	ATC.finalcart();
}
}

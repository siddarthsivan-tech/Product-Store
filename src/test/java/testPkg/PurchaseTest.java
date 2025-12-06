package testPkg;

import org.testng.annotations.Test;

import basePkg.BaseClass;
import pagepkg.AddToCart;
import pagepkg.Purchase;

public class PurchaseTest extends BaseClass {
AddToCart ATC;
Purchase PS;

@Test
public void verifyPurchase() throws InterruptedException {
	ATC=new AddToCart(driver);
	PS=new Purchase(driver);
	ATC=new AddToCart(driver);
	Thread.sleep(2000);
	ATC.clickbutton();
	Thread.sleep(2000);
	ATC.alert();
	Thread.sleep(2000);
	ATC.finalcart();
	Thread.sleep(2000);
	PS.purchasebtn();
	
}
}

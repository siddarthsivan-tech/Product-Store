package testPkg;

import org.testng.annotations.Test;

import basePkg.BaseClass;
import pagepkg.Signup;

public class SignupTest extends BaseClass {
Signup sp;
@Test
public void verifysignup() throws InterruptedException {
	sp=new Signup(driver);
	sp.clickSignup();
	Thread.sleep(2000);
	sp.setvalues();
	sp.clickSignupbtn();
}
}

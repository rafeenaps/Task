package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.LoginPage;

public class LoginTest  extends BaseClass{
	
	@Test
	public void testLogin()
	{
		LoginPage ob=new LoginPage(driver);
		ob.setValues("abcd@gmail.com","abcdabd");
		ob.login();
		driver.navigate().back();
	}

}

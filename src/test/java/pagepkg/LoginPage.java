package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	@FindBy(name="email")
	WebElement fbemail;
	
	@FindBy(name="pass")
	WebElement passwrd;
	
	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]")
	WebElement fbloginbutton;
	
	public  LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void setValues(String email,String password)
	{
		fbemail.sendKeys(email);
		passwrd.sendKeys(password);
	}
	public void login()
	{
		fbloginbutton.click();
	}

}

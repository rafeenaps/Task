package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateaccntPg {
	

	WebDriver driver;
	@FindBy(xpath="//*[@id=\"login_form\"]/div/div[1]/div/div[5]/div/a/div/div[1]")
	WebElement createbutton;
	@FindBy(xpath="//*[@id=\"_R_1cl2p4jikacppb6amH1_\"]")
	WebElement fstname;
	@FindBy(xpath="//*[@id=\"_R_1kl2p4jikacppb6amH1_\"]")
	WebElement srname;
	public void create()
	{
		createbutton.click();
	}
	public  CreateaccntPg(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void setValues(String firstname, String surname )
	{
		fstname.sendKeys(firstname);
		srname.sendKeys(surname);
	}
}

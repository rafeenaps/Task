package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.CreateaccntPg;

public class CreateaccntTest extends BaseClass{
	
	@Test
	public void testCreate()
	{
		CreateaccntPg ob=new CreateaccntPg(driver);
		ob.create();
		ob.setValues("rafeena", "ps");
		driver.navigate().back();
	}
	
	

}

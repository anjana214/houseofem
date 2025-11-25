package houseofem5_Testpkg;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import houseofem5_Pagepkg.Hem5_HomePage;

public class Hem5_HomeTest extends Hem5_HomePage{
	 public Hem5_HomeTest(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}


	 Hem5_HomePage hp;
		

	  @Test
	    public void validateHomePage() {
	 hp = new  Hem5_HomePage(driver);

	        Assert.assertTrue(hp.isLogoDisplayed(), "Logo not displayed");
	        Assert.assertTrue(hp.getPageTitle().contains("House of EM5"), "Title mismatch");
	    }
}

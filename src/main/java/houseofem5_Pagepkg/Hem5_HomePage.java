package houseofem5_Pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Hem5_HomePage {
	 protected WebDriver driver;

	    By logo = By.xpath("//img[contains(@class,'logo')]");
	    By titleElement = By.tagName("title");

	    public Hem5_HomePage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public boolean isLogoDisplayed() {
	        return driver.findElement(logo).isDisplayed();
	    }

	    public String getPageTitle() {
	        return driver.getTitle();
	    }
}

package houseofem5_Basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;

public class Houseofem5_BaseClass {
	public static WebDriver driver;
	@BeforeMethod
	public void browserLaunch() {
		driver=new ChromeDriver();
		driver.get("https://www.houseofem5.com/");
		driver.manage().window().maximize();	
	}
}

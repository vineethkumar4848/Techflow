package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {
	WebDriver driver;
	By Header = By.xpath("//h2");
	By Username = By.name("uid");
	By Password = By.name("password");
	By Submit = By.xpath("//tr[3]/td[2]/input[1]");
	String URL = ("https://demo.guru99.com/V4");
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	public void verifyHeader() {
		String GetHeaderText = driver.findElement(Header).getText();
		Assert.assertEquals(GetHeaderText, "Guru99 Bank","NotMaching");
	}
	public void URL() {
		driver.get(URL);
	}
	
	public void VerifyLogin() {
		driver.findElement(By.name("uid")).sendKeys("mngr631253");
		driver.findElement(By.name("password")).sendKeys("gYpesyp");
		driver.findElement(By.name("btnLogin")).click();
	}
	
}

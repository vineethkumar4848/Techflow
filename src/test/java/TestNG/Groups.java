package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Groups {
	WebDriver driver;
	@Test(priority=1,groups = {"sanity"})
	void OpenApp()
	{
		driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
	}
	@Test(priority=2,groups = {"sanity"})
	void Login() {
		driver.findElement(By.name("uid")).sendKeys("mngr631253");
		driver.findElement(By.name("password")).sendKeys("gYpesyp");
		driver.findElement(By.name("btnLogin")).click();
	}
	@Test(priority=3,groups = {"sanity","Regression"})
	void search()
	{
		System.out.println("This is Search");
	}
	@Test(priority=4)
	void closeapp()
	{
		driver.close();
	}
}

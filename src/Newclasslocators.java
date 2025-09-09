import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Newclasslocators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\chromedriver_win32 (1)\\chromedriver.exe");
		//webDriver.chrome.driver-->Value of path
		WebDriver driver = new ChromeDriver();
		//Implicit wait - 5 seconds
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		//to find elements
		driver.findElement(By.id("inputUsername")).sendKeys("rastogimukul00@gmail.com");
		driver.findElement(By.name("inputPassword")).sendKeys("xyz@123");
		//to sign in
		driver.findElement(By.className("signInBtn")).click();
		//to forgot password
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		
		//Link Text Locator
		driver.findElement(By.linkText("Forgot your password?")).click();
		//To pause the script : will have to give time to process the code
		//Thread.sleep(1000);
		//Xpath Locator
		driver.findElement(By.xpath("//input[@placeholder ='Name']")).sendKeys("Mukul");
		//By using Css Selector
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("rastogimukul00@gmail.com");
		//To clear Email by using css selector
		//driver.findElement(By.cssSelector("input[placeholder='Email']")).clear();
		//To clear email by using Xpath
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
		//Enter email by using Css
		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("rastogimoney00@gmail.com");
		//By xpath with parent tag
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("9084817817");
		//By using Css
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		//Login by using Xpath parent child locator
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		//By using Css regular expression Css (*)
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("chkboxOne")).click();
		//By Xpath Regular expression
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();

	}
           //customized CSS and Xpath supported by Selenium WebDriver.
	       //CSS - tagname[atribute='value'] , Xpath -//tagname[@attribute='value']
}

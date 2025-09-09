import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.google.common.base.Function;

public class FluentWaittest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\chromedriver_win32 (1)\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		driver.findElement(By.cssSelector("[id='start'] button")).click();
		//Fluent Wait
		Wait<WebDriver> wait =new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(3)).ignoring(Exception.class);
		
				WebElement selenium =wait.until(new Function<WebDriver, WebElement>() {
					public WebElement apply(WebDriver driver) {
					 if(driver.findElement(By.cssSelector("[id='finish'] h4")).isDisplayed())
					 {
						 return driver.findElement(By.cssSelector("[id='finish'] h4"));
					 }
					 else
						 return null;
					}
					});
				System.out.println(driver.findElement(By.cssSelector("[id='finish'] h4")).getText());
	}
}
//Note: Both WebDriver wait and FluentWait are two separate classes implementing two common wait interface

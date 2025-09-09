import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class CalendarHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\chromedriver_win32 (1)\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.path2usa.com/travel-companion/");
		//Now we have to select a particular date i.e, 13
		WebElement java=driver.findElement(By.xpath("//*[@id='form-field-travel_comp_date']"));
		Thread.sleep(3000);
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", java);
	    Thread.sleep(800);
	    java.click();
		
//		while(!(driver.findElement(By.cssSelector("span[title='Scroll to increment']"))).getText().contains("December "))
//		{ 
//			Thread.sleep(3000);
//			driver.findElement(By.xpath("//span[@class='flatpickr-next-month']//*[name()='svg']")).click(); 
//		}
	    List<WebElement> dates=driver.findElements(By.cssSelector("span[class='flatpickr-day ']"));
		//Grab common attribute//PUt into list and iterate
		int count=driver.findElements(By.cssSelector("span[class='flatpickr-day ']")).size();
		
		for(int i=0;i<count;i++)
		{
			String text=driver.findElements(By.xpath("//span[@class='flatpickr-day ']")).get(i).getText();
			if(text.equalsIgnoreCase("23"))
			{
				driver.findElements(By.xpath("//span[@class='flatpickr-day ']")).get(i).click();
				break;
			}
		}

	}

}

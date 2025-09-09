import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CartItems {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Declaring Arrays 
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		String[] itemsNeeded = {"Cucumber","Brocolli","Beetroot"};
		int j=0;
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		Thread.sleep(3000);
		//to get the list of all elements present 
		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		
		for(int i=0;i<products.size();i++)
		{
			//format it to get actual vegetables name without -KG
			String[] name=products.get(i).getText().split("-");
			String formattedName=name[0].trim();
			//convert array to arrayList to for easy search
			/* Check whether the name you extracted is present in array or not */
			
			List itemsNeededList = Arrays.asList(itemsNeeded);
		
			if(itemsNeededList.contains(formattedName))
			{
				j++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).getText();
				
				if(j==itemsNeeded.length)
				{
					break;
				}
			}
		}

	}

}

import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksCount {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\chromedriver_win32 (1)\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.rahulshettyacademy.com/AutomationPractice/");
		//1.Give me the count of links on the webPage || By anchor tag a
		System.out.println(driver.findElements(By.tagName("a")).size());
		//2.Give me the count of links present in the footer of the WebPage
		//We need to create a Mini driver so that the diver can count the links of footer
		WebElement footerdriver=driver.findElement(By.id("gf-BIG")); //Limiting WebDriver
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
		//3.How to count the links of column 1 in the footer
		WebElement column1driver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(column1driver.findElements(By.tagName("a")).size());
		//4.Click on each link in the column 1 and check if the pages are opening
		//By using for loop we will configure this
		for(int i=1;i<column1driver.findElements(By.tagName("a")).size();i++)
		{
			//To click on links and go back and then click again is not the solution so here we use keys to click on the links in one go
			String clickonlinksTab=Keys.chord(Keys.CONTROL,Keys.ENTER);
			column1driver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinksTab); //this is a keyboad event we have to pass those using sendkeys
			Thread.sleep(5000L);
		}//this code opens all the tabs
		Set<String> abc=driver.getWindowHandles();
		Iterator<String> it=abc.iterator();
		//we will use while loop here to open the tabs in separate windows
		while(it.hasNext())
		{
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
		}//this will iterate each and every tab and give you the title of the page
		

	}

}

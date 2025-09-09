import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentCall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\chromedriver_win32 (1)\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("checkBoxOption2")).click();
		String abc=driver.findElement(By.cssSelector("label[for='benz']")).getText();
		WebElement dropdown =driver.findElement(By.id("dropdown-class-example"));
		Select s=new Select(dropdown);
		s.selectByVisibleText(abc);
		driver.findElement(By.name("enter-name")).sendKeys(abc);
		driver.findElement(By.id("alertbtn")).click();
		String text=driver.switchTo().alert().getText();
		if(text.contains(abc))
		{
			System.out.println("Alert success");
		}
		else
		{
			System.out.println("Test Failed");
		}
		
		

	}

}

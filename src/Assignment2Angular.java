import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;

public class Assignment2Angular {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.name("name")).sendKeys("Mukul");
		driver.findElement(By.cssSelector("input[name='email']")).sendKeys("rastogimukul00@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("Mukul");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.id("exampleFormControlSelect1")).click();
		driver.findElement(By.xpath("//*[@id=\"exampleFormControlSelect1\"]/option[1]")).click();
		driver.findElement(By.id("inlineRadio1")).click();
		driver.findElement(By.cssSelector("input[name='bday']")).sendKeys("04/03/2000");
		driver.findElement(By.xpath("//input[@class='btn btn-success']")).click();
		System.out.println(driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']")).getText());
		
		//Alternative
//		driver.findElement(By.name("name")).sendKeys("rahul");
//		driver.findElement(By.name("email")).sendKeys("hello@abc.com");
//		driver.findElement(By.id("exampleInputPassword1")).sendKeys("123456");
//		driver.findElement(By.id("exampleCheck1")).click();
//		WebElement dropdown = driver.findElement(By.id("exampleFormControlSelect1"));
//		Select abc = new Select(dropdown);
//		abc.selectByVisibleText("Female");
//		driver.findElement(By.id("inlineRadio1")).click();
//		driver.findElement(By.name("bday")).sendKeys("02/02/1992");
//		driver.findElement(By.cssSelector(".btn-success")).click();
//		System.out.println(driver.findElement(By.cssSelector(".alert-success")).getText());
		

	}

}

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowactivities {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\ChromeDriver\\chromedriver_win32\\chromedriver.exe");
		//webDriver.chrome.driver-->Value of path
		WebDriver driver = new ChromeDriver();
//		to see the things in maximise,fullscreen mode
		driver.manage().window().maximize();
		driver.get("https://google.com");
		//Another way which helps to go another webpage from browser current window
		driver.navigate().to("https://rahulshettyacademy.com/locatorspractice/");
		//To go back
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();

	}

}

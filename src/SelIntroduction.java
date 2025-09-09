import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SelIntroduction {


	public static void main(String[] args) {
		
		
		
		//Invoking Browser
		//Chrome - chromedriver ->methods close get
		//Firefox - FirefoxDriver - methods close,get
		//Safari - SafariDriver - methods close,get
		//WebDriver methods + own class methods 
		
		//Chromedriver.exe-->For Chrome browser
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\ChromeDriver\\chromedriver_win32\\chromedriver.exe");
		//webDriver.chrome.driver-->Value of path
		WebDriver driver = new ChromeDriver();
		
		//For Edge Browser
//		System.setProperty("webdriver.edge.driver", "C:\\Users\\MO20343606\\Downloads\\ChromeDriver\\Edge driver\\edgedriver_win64\\msedgedriver.exe");
//		WebDriver driver = new EdgeDriver();
		
		driver.get("https://mvnrepository.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.close();

	}

}

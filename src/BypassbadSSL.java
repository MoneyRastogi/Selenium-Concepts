import java.util.Arrays;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class BypassbadSSL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		//for edge
		EdgeOptions option1 =new EdgeOptions();
		//for firefox
		FirefoxOptions options2 = new FirefoxOptions();
		options.setAcceptInsecureCerts(true);
		//to accept proxy in the browser
		Proxy proxy= new Proxy();
		options.setCapability("proxy", false);
		//For more visit --https://chromedriver.chromium.org/capabilities
		//Block pop-up windows
		ChromeOptions options3 = new ChromeOptions();
		options.setExperimentalOption("excludeSwitches",
		Arrays.asList("disable-popup-blocking"));
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\MO20343606\\Downloads\\chromedriver_win32 (1)\\chromedriver.exe");
		WebDriver driver=new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());

	}

}

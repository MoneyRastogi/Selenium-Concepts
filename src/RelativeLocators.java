import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class RelativeLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		//First we locate the element to which the label is located above
		WebElement nameEditBox=driver.findElement(By.cssSelector("[name='name']"));
		//Above relative locator
		System.out.println(driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText());
		WebElement dateOfBirth=driver.findElement(By.cssSelector("[for='dateofBirth']"));
		//relative locators do not support Flex HTML element //Below relative locator
		driver.findElement(with(By.tagName("input")).below(dateOfBirth)).click();
		//Left relative locator
		WebElement IceCreamLabel=driver.findElement(By.xpath("//label[@for='exampleCheck1']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(IceCreamLabel)).click();
		//Right relative locator
		WebElement RadioButton=driver.findElement(By.id("inlineRadio1"));
		System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(RadioButton)).getText());

	}

}

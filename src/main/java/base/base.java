package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class base {

public WebDriver driver;

String url="https://www.tutorialspoint.com/selenium/practice/register.php";

@BeforeTest
public void setup() {
	
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get(url);
}
@AfterTest
public void url() {
	driver.close();
}
}

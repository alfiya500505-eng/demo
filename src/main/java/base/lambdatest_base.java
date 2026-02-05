package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class lambdatest_base {
public WebDriver driver;


@BeforeTest
public void start() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://ecommerce-playground.lambdatest.io/index.php?route=common/home");
}

@AfterTest
public void end() {
	driver.close();
}
}

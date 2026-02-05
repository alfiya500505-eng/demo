package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class lambdatest_log {

public WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"column-right\"]/div/a[1]") WebElement login;
	@FindBy(xpath = "//input[@id='input-email']") WebElement user;
	@FindBy(xpath = "//input[@id='input-password']") WebElement pass;
	@FindBy(xpath = "//input[@value='Login' and @type='submit']") WebElement button;
	
public lambdatest_log(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);	
	}
	
public void loginlink() {
	login.click();
}
public void username(String name) {
	user.sendKeys(name);
}
public void passwordfiled(String password) {
	pass.sendKeys(password);
}
public void login() {
	button.click();
}
public boolean checkloginbutton() {
	return button.isEnabled();
	
}
}

package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Log_in {
	
public WebDriver driver;

@FindBy(name = "email") WebElement userName;
@FindBy(id = "password") WebElement pass;
@FindBy(xpath = "//input[@value='Login']") WebElement login;
@FindBy(xpath = "//a[text()='New User']") WebElement newUser;

public Log_in(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

public void User_name(String name) {
	userName.sendKeys(name);	
}
public void Pass_word(String password) {
	pass.sendKeys(password);
}
public void log_in() {
	login.click();
}
public void new_user() {
	newUser.click();
}
}

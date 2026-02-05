package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registration {
	
public WebDriver driver;

@FindBy(id = "firstname") WebElement firstName;
@FindBy(id = "lastname") WebElement lastName;
@FindBy(id = "username") WebElement userName;
@FindBy(id = "password") WebElement password;
@FindBy(xpath = "//input[@value='Register']") WebElement register;
@FindBy(xpath = "//a[text()='Back to Login']") WebElement backLog;

public Registration(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}

public void first_Name(String fname) {
	firstName.sendKeys(fname);
	}
public void last_Name(String lname) {
	lastName.sendKeys(lname);
}
public void user_Name(String Uname) {
	userName.sendKeys(Uname);
}
public void password(String pass) {
	password.sendKeys(pass);
}
public void Register() {
	register.click();
}
public void BacktoLogin() {
	backLog.click();
}
}
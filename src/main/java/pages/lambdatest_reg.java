package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class lambdatest_reg {
	
public WebDriver driver;

@FindBy(xpath = "//*[@id=\"widget-navbar-217834\"]/ul/li[6]/a/div/span") WebElement account;
@FindBy(xpath = "//*[@id=\"widget-navbar-217834\"]/ul/li[6]/ul/li[2]/a/div/span") WebElement register;
@FindBy(id = "input-firstname") WebElement firstname;
@FindBy(id = "input-lastname") WebElement lastname;
@FindBy(id = "input-email") WebElement email;
@FindBy(xpath = "//input[@id='input-telephone']") WebElement phone;
@FindBy(xpath = "//input[@id='input-password']") WebElement pass;
@FindBy(xpath = "//input[@id='input-confirm']") WebElement passconfirm;
@FindBy(xpath = "//label[@for='input-agree']") WebElement checkbox;
@FindBy(xpath = "//input[@type='submit']") WebElement submit;
@FindBy(css = "#column-right > div > a:nth-child(14)") WebElement logout;

public lambdatest_reg(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);	
}
public void Account_Element() {
	Actions act= new Actions(driver);
	act.moveToElement(account).build().perform();
}
public void Register() {
	register.click();
}
public String checkRegister() {
	return driver.getCurrentUrl();
}
public void first_Name(String name) {
	firstname.sendKeys(name);
}
public void last_Name(String lname) {
	lastname.sendKeys(lname);
}
public void e_mail(String mail) {
	email.sendKeys(mail);
}
public void phone_no(String num) {
	phone.sendKeys(num);
}
public void pass_word(String password) {
	pass.sendKeys(password);
}
public void confirm_pass(String conpass) {
	passconfirm.sendKeys(conpass);
}
public void tick() {
	checkbox.click();
}
public void button() {
	submit.click();
}
public void log_out() {
	
	logout.click();
}
}

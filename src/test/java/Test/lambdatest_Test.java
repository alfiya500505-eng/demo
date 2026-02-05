package Test;

import java.time.Duration;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.lambdatest_base;
import pages.lambdatest_log;
import pages.lambdatest_reg;

public class lambdatest_Test extends lambdatest_base{
@Test(priority=0)
public void registration_page() {
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	lambdatest_reg r= new lambdatest_reg(driver);
	
	
	r.Account_Element();
	r.Register();
	SoftAssert s=new SoftAssert();
	String actual=r.checkRegister();
	s.assertEquals(actual, "https://ecommerce-playground.lambdatest.io/index.php?route=account/register");
	r.first_Name("Adarv");
	r.last_Name("S");
	r.e_mail("adharvr45@gmail.com");
	r.phone_no("9358549083");
	r.pass_word("lambdatest@123");
	r.confirm_pass("lambdatest@123");
	r.tick();
	r.button();
	r.log_out();
	s.assertAll();
}
@Test (priority=1)	
public void login_page() {
	
	lambdatest_log l=new lambdatest_log(driver);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	l.loginlink();
	l.username("adharvr45@gmail.com");
	l.passwordfiled("lambdatest@123");

	l.login();
	SoftAssert s=new SoftAssert();
	boolean actual=l.checkloginbutton();
	s.assertTrue(actual);
	s.assertAll();
	
}
}


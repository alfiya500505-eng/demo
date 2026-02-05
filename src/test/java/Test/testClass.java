package Test;

import java.time.Duration;

import org.testng.annotations.Test;

import base.base;
import pages.Log_in;
import pages.Registration;

public class testClass extends base{
	
@Test(priority=0)

public void test() {

	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Registration r=new Registration(driver);
	r.first_Name("Alfiya");
	r.last_Name("S");
	r.user_Name("Alfiyas");
	r.password("alfiya@123");
	r.Register();
	r.BacktoLogin();
}

@Test(priority=1)
public void test2() {
	Log_in l=new Log_in(driver);
	l.User_name("Alfiyas");
	l.Pass_word("alfiya@123");
	l.log_in();
	l.new_user();
	
}
}
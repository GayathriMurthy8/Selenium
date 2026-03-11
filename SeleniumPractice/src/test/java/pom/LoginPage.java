package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
//Declaration
	@FindBy(name = "email")
	private WebElement untbx;
	
	@FindBy(id = "pass")
	private WebElement pwtb;
	
	@FindBy(name ="login")
	private WebElement lgbtn;
	
	//Initillazation
	
	public LoginPage(WebDriver d) {
		PageFactory.initElements(d, this);
	}

	
	
	//Utilization
	
	
	
	public WebElement getUntbx() {
		return untbx;
	}

	public WebElement getPwtb() {
		return pwtb;
	}

	public WebElement getLgbtn() {
		return lgbtn;
	}
}

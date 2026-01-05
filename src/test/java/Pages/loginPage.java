package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class loginPage {
	
	private Locator usernameLocator;
	private Locator passwordLocator;
	private Locator signinbuttonLocator;
	
	public loginPage(Page page) {
		
		usernameLocator = page.locator("#username");
		passwordLocator = page.locator("#password");
		signinbuttonLocator = page.locator("#kc-login");
	}
	
	public void loginToWebsite(String user, String pass) {
		
		usernameLocator.fill(user);
		passwordLocator.fill(pass);
		signinbuttonLocator.click();
		
	}

}

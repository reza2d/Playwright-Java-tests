package PageObjectModel;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PageObjectModelTest {
	
	@Test
	public void createDomain() {
		
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.navigate("https://dynova.demoex.ir/");
		page.locator("#username").fill("reza");
		page.locator("#password").fill("12345");
		page.locator("#kc-login").click();
	}
}

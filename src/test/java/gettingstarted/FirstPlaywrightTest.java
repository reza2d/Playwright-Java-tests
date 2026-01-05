package gettingstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FirstPlaywrightTest {

	public static void main(String[] args) {
		
		Playwright pw = Playwright.create();
		BrowserType browserType = pw.chromium();
	//	BrowserType browserType = pw.firefox();
		Browser browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(3000).setChannel("msedge"));
		Page page =  browser.newPage();
		page.navigate("https://dynova.demoex.ir/");
		String title = page.title();
		System.out.println("The page title is: " + title);
		
	//	page.close();
	//	browser.close();
	//	pw.close();
		
	}

}

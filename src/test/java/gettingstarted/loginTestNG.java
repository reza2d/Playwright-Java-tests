package gettingstarted;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class loginTestNG {
	
	@Test

	public void loginTest() {
		
		Browser browser = null;
		Page page = null;
		try {
		browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		page = browser.newPage();
		page.navigate("https://dynova.demoex.ir/");
	//	PlaywrightAssertions.assertThat(page).hasTitle("Sign in");
		page.waitForTimeout(3000);
		Assert.assertTrue(page.title().contains("Sign in"));
		
		page.locator("#username").fill("reza");
		page.locator("#password").fill("12345");
		page.locator("#kc-login").click();
	//	PlaywrightAssertions.assertThat(page.getByText("ادامه")).isVisible();
		page.waitForTimeout(2000);
		Assert.assertTrue(page.getByText("ادامه").isVisible());
		page.getByText("ادامه").click();
		PlaywrightAssertions.assertThat(page.getByAltText("Melat-logo")).isVisible();
		page.getByText("دیتا مدلینگ").nth(0).click();
		page.getByText("مشاهده").nth(0).click();
		PlaywrightAssertions.assertThat(page.getByText("افزودن دامنه جدید")).isVisible();
		page.getByText("افزودن دامنه جدید").click();
		PlaywrightAssertions.assertThat(page.getByText("ساخت دامنه")).isVisible();
		
		String domainName = "test_" + System.currentTimeMillis();
		String domainTitle = "test" + System.currentTimeMillis();
		
		page.locator("#domain-name").fill(domainName);
		page.locator("#domain-title").fill(domainTitle);
		page.getByText("ثبت").click();
		PlaywrightAssertions.assertThat(page.getByText(domainName)).isVisible();
		page.waitForTimeout(2000);
		}
	
	finally {
		page.close();
		browser.close();
	}

	}

}

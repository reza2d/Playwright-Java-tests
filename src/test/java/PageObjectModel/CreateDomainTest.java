package PageObjectModel;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import Pages.createDomainPage;
import Pages.dashboardPage;
import Pages.domainsPage;
import Pages.loginHistoryPage;
import Pages.loginPage;

public class CreateDomainTest {
	
	@Test

	public void loginTest() {
		
		Browser browser = null;
		Page page = null;
		try {
		browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		page = browser.newPage();
		page.navigate("https://dynova.demoex.ir/");
	//	PlaywrightAssertions.assertThat(page).hasTitle("Sign in");
		page.waitForTimeout(5000);
		Assert.assertTrue(page.title().contains("Sign in"));
		
		loginPage login = new loginPage(page);
		loginHistoryPage loginHistory = new loginHistoryPage(page);
		dashboardPage dashboard = new dashboardPage(page);
		domainsPage domains = new domainsPage(page);
		createDomainPage createDomain = new createDomainPage(page);
		
		login.loginToWebsite("reza","12345");
	//	PlaywrightAssertions.assertThat(page.getByText("ادامه")).isVisible();
		page.waitForTimeout(2000);
		PlaywrightAssertions.assertThat(page.getByText("ادامه")).isVisible();
		loginHistory.clickContinueButton();
		PlaywrightAssertions.assertThat(page.getByAltText("Melat-logo")).isVisible();
		dashboard.navigateToDomains();
		PlaywrightAssertions.assertThat(page.getByText("افزودن دامنه جدید")).isVisible();
		domains.clickAddnewDomain();
		PlaywrightAssertions.assertThat(page.getByText("ساخت دامنه")).isVisible();
		
		String domainName = "test_" + System.currentTimeMillis();
		String domainTitle = "test" + System.currentTimeMillis();
		
		createDomain.fillDomainName(domainName);
		createDomain.fillDomainTitle(domainTitle);
		createDomain.clickConfirmButton();
		PlaywrightAssertions.assertThat(page.getByText(domainName)).isVisible();
		page.waitForTimeout(2000);
		}
	
	finally {
		page.close();
		browser.close();
	}

	}

}

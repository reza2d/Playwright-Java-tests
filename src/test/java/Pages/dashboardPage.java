package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class dashboardPage {
	
	private Locator dataModeling;
	private Locator observe;
	
	public dashboardPage(Page page) {
		
		dataModeling = page.getByText("دیتا مدلینگ").nth(0);
		observe = page.getByText("مشاهده").nth(0);
	}
	
	public void navigateToDomains() {
		
		dataModeling.click();
		observe.click();
	}
}

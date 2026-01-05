package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class createDomainPage {
	
	private Locator domainName;
	private Locator domainTitle;
	private Locator confirmButton;
	
	public createDomainPage(Page page) {
		
		domainName = page.locator("#domain-name");
		domainTitle = page.locator("#domain-title");
		confirmButton = page.getByText("ثبت");
	
	}
	
	public void fillDomainName(String name) {
		
		domainName.fill(name);
	}
	
	public void fillDomainTitle(String title) {
		
		domainTitle.fill(title);
	}
	
	public void clickConfirmButton() {
		confirmButton.click();
	}
}

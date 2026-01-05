package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class domainsPage {
	
	private Locator addNewDomainButton;
	
	public domainsPage (Page page) {
		
		addNewDomainButton = page.getByText("افزودن دامنه جدید");
	}
	
	public void clickAddnewDomain() {
		addNewDomainButton.click();
	}
}

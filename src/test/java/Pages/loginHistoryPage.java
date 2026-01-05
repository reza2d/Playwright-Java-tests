package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class loginHistoryPage {
	
	private Locator continueButton;
	
	public loginHistoryPage(Page page) {
		
		continueButton = page.getByText("ادامه");
	}
	
	
	public void clickContinueButton() {
		continueButton.click();
	}

}

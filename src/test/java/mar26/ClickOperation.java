package mar26;

import java.util.Arrays;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ClickOperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Playwright playwright=Playwright.create();
		
		Browser browser=playwright.chromium().launch(new LaunchOptions()
				.setHeadless(false)
				.setArgs(Arrays.asList("--start-maximized"))
				);
		
		BrowserContext context=browser.newContext(new Browser.NewContextOptions()
				.setViewportSize(null)
				);
		
		Page page=context.newPage();
		
		page.navigate("https://www.leafground.com/dashboard.xhtml");
		
		Locator menuItem2=page.locator("//i[contains(@class,'pi pi-server layout-menuitem-icon')]");
		menuItem2.click();
		
		Locator textboxOption=page.locator("//span[text()='Text Box']");
		textboxOption.click();
		
		page.close();
		browser.close();
		playwright.close();

	}

}

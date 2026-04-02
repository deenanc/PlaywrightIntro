package apr26;

import java.util.Arrays;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TextBoxPractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Playwright playwright=Playwright.create();
		
		Browser browser=playwright.chromium().launch(new LaunchOptions()
				.setHeadless(false)
				.setArgs(Arrays.asList("--start-maximized")));
		
		BrowserContext context=browser.newContext(new Browser.NewContextOptions()
				.setViewportSize(null));
		
		Page page=context.newPage();
		
		page.navigate("https://www.leafground.com/dashboard.xhtml");
		
		Locator serverButton=page.locator("//i[contains(@class,'server layout')]");
		serverButton.waitFor();
		serverButton.click();
		
		Locator textBoxButton=page.locator("//span[text()='Text Box']");
		textBoxButton.click();
		
		Locator fillTextbox=page.locator("//input[@id='j_idt88:name']");
		fillTextbox.fill("John Doe");
		
		Locator appendTextbox=page.locator("//input[@id='j_idt88:j_idt91']");
		//appendTextbox.pressSequentially(", Tamil Nadu");
		appendTextbox.click();
		page.keyboard().type(", Tamil Nadu");
		
		Locator verifyTextbox=page.locator("//input[@id='j_idt88:j_idt93']");
		boolean isEnabled=verifyTextbox.isEnabled();
		System.out.println("is textbox enabled? - "+isEnabled);
		
		Locator clearTextbox=page.locator("//input[@id='j_idt88:j_idt95']");
		clearTextbox.clear();
		
		Locator retriveTextbox=page.locator("//input[@id='j_idt88:j_idt97']");
		String input=retriveTextbox.inputValue();
		System.out.println("Retrived text is "+input);
		
		page.close();
		browser.close();
		playwright.close();
		

	}

}

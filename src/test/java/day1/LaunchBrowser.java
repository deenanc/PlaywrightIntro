package day1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LaunchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Playwright playwright=Playwright.create();
		Browser browser=playwright.chromium().launch(new LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		page.navigate("https://ecommerce-playground.lambdatest.io/");
		
		Locator myAccount=page.locator("(//span[contains(text(),'My account')])[last()]");
		myAccount.hover();
		
		Locator loginOption=page.locator("(//span[contains(text(),' Login')])");
		loginOption.click();
		
		Locator mail=page.locator("//input[@id='input-email']");
		mail.fill("Koushik350@gmail.com");
		
		Locator password=page.locator("//input[@placeholder='Password']");
		password.fill("Pass123$");
		
		Locator loginButton=page.locator("//input[@value='Login']");
		loginButton.click();

	}

}

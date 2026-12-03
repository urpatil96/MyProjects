package gettingstarted;

import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class AppScreenshot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 try (Playwright playwright = Playwright.create()) {
			 
			 BrowserType browserType = playwright.chromium();
			 Browser browser= browserType.launch(new BrowserType.LaunchOptions().setHeadless(false));
				
		     // Browser browser = playwright.webkit().launch();
		      Page page = browser.newPage();
		      page.navigate("https://playwright.dev/");
		      page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("example1.png")));
		    }

	}

}

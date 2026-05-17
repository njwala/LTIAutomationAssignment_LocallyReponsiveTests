package interviewpreps_assignments;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrokenLinks {
	public static void main(String[] args) throws IOException {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(chromeOptions);
		driver.get(
				"C:\\Users\\ASUS\\eclipse-workspace\\LTIAssignment\\src\\main\\java\\interviewpreps_assignments\\brokenLinks.html");
		List<WebElement> aListElements = driver.findElements(By.tagName("a"));
		System.out.println(aListElements.size());

		for (WebElement link : aListElements) {
			// System.out.println("links:" +link.getDomAttribute("href"));
			String url = link.getDomAttribute("href");
			checkBrokenLinks(url);
		}

	}

	public static void checkBrokenLinks(String url) throws IOException {

		try {
			
		URL urlLink = new URL(url);
		HttpURLConnection urlConnection = (HttpURLConnection) urlLink.openConnection();
		urlConnection.setRequestMethod("HEAD");
		urlConnection.connect();
		int statusCode = urlConnection.getResponseCode();
		if (statusCode >= 400) {
			System.out.println("Broken links: " + url);
		} else if (statusCode >= 200 && statusCode < 400) {
			System.out.println("Valid links:" + url);
		}

	}catch(UnknownHostException e) {
		System.out.println("Caught the exception for broken links:"+e.getMessage());
	}

  }
}

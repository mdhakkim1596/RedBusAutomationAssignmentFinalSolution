package com.redbus;

import java.nio.channels.FileLockInterruptionException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedBusAutomationAssignmentFinalSolution {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions chromeoptions = new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");

		WebDriver driver = new ChromeDriver(chromeoptions);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		driver.get("https://www.redbus.in/");

		By sourceButtonLocator = By.xpath("(//div[contains(@class,'srcDestWrapper')])[1]");
		WebElement sourceButton = wait.until(ExpectedConditions.visibilityOfElementLocated(sourceButtonLocator));
		sourceButton.click();

		By searchSuggestionSectionLocator = By.xpath("//div[contains(@class,'searchSuggestionWrapper')]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchSuggestionSectionLocator));

		selectLocator(driver, wait, "Mumbai"); // from location
		selectLocator(driver, wait, "Pune"); // to location

		By searchButtonLocator = By.xpath("//button[contains(@class,'searchButtonWrapper')]");
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator));
		searchButton.click();

		By primoButtonLocator = By.xpath("//div[contains(text(),'Primo Bus')]");
		WebElement primoButton = wait.until(ExpectedConditions.elementToBeClickable(primoButtonLocator));
		primoButton.click();

		By eveningButtonLocator = By.xpath("//div[contains(text(),'18:00-24:00')]");
		WebElement eveningButton = wait.until(ExpectedConditions.elementToBeClickable(eveningButtonLocator));
		eveningButton.click();

		By subTitleLocator = By.xpath("//span[contains(@class,'subtitle')]");
		WebElement subTitleText = null;

		if (wait.until(ExpectedConditions.textToBePresentInElementLocated(subTitleLocator, "buses"))) {
			subTitleText = wait.until(ExpectedConditions.visibilityOfElementLocated(subTitleLocator));
		}
		System.out.println(subTitleText.getText());

		By tupleWrapperLocator = By.xpath("//li[contains(@class,'tupleWrapper')]");
		By busesNameLocator = By.xpath(".//div[contains(@class,'travelsName')]");

		JavascriptExecutor js = (JavascriptExecutor) driver;

		while (true) {
			List<WebElement> rowList = wait
					.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupleWrapperLocator));
			List<WebElement> endOfList = driver.findElements(By.xpath("//span[contains(text(),'End of list')]"));

			if (!endOfList.isEmpty()) {
				break;
			}

			js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth'})", rowList.get(rowList.size() - 3));
		}

		List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupleWrapperLocator));
		for (WebElement row : rowList) {
			String busName = row.findElement(busesNameLocator).getText();
			System.out.println(busName);
		}

		System.out.println("Total Number of Buses Loaded with Primo and Evening Filter: " + rowList.size());

	}

	public static void selectLocator(WebDriver driver, WebDriverWait wait, String locationData) {
		WebElement searchTextBoxElement = driver.switchTo().activeElement();
		searchTextBoxElement.sendKeys(locationData);

		By searchCategoryLocator = By.xpath("//div[contains(@class,'searchCategory')]");
		List<WebElement> searchList = wait
				.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchCategoryLocator, 2));
		System.out.println(searchList.size());

		WebElement locationSearchResult = searchList.get(0);

		By locationNameLocator = By.xpath(".//div[contains(@class,'listHeader')]");
		List<WebElement> locationList = locationNameLocator.findElements(locationSearchResult);
		System.out.println(locationList.size());

		for (WebElement location : locationList) {
			String fName = location.getText();
			System.out.println(fName);

			if (fName.equalsIgnoreCase(locationData)) {
				location.click();
				break;
			}
		}
	}
}

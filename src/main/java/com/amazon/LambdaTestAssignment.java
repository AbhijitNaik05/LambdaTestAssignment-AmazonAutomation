package com.amazon;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LambdaTestAssignment {

	public static void main(String[] args) {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		WebDriver wd = new ChromeDriver(chromeOptions);
		wd.get("https://www.amazon.in/");
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));
		By searchTextBoxLocator = By.id("twotabsearchtextbox");
		WebElement searchTextbox = wait.until(ExpectedConditions.visibilityOfElementLocated(searchTextBoxLocator));
		searchTextbox.sendKeys("iphone");
		By searchButtonLocator = By.id("nav-search-submit-button");
		WebElement searchButton = wait.until(ExpectedConditions.visibilityOfElementLocated(searchButtonLocator));
		searchButton.click();

		By productListLocator = By.xpath("//div[@data-cy='asin-faceout-container']");
		List<WebElement> productList = wait
				.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productListLocator));

		System.out.println(productList.size());
		List<Product> productPOJOlist = new ArrayList<Product>();

		for (WebElement product : productList) {
			By productNameLocator = By.tagName("h2");
			WebElement productNameElement = product.findElement(productNameLocator);

			String productName = productNameElement.getText();

			By produtPriceLocator = By.xpath(".//span[@class='a-price-whole']");
			List<WebElement> productpriceListElement = product.findElements(produtPriceLocator);
			String productPrice;
			if (productpriceListElement.size() > 0) {
				productPrice = productpriceListElement.get(0).getText();
				// System.out.println(productPrice);
			} else {
				productPrice = "Not Available";
				// System.out.println(productPrice);
			}

			By productLinkLocator = By.xpath(".//a[contains(@class,'a-link-normal')]");
			WebElement productLinkElement = product.findElement(productLinkLocator);
			// System.out.println(productLinkElement.getAttribute("href"));

			By addToCartLocator = By.xpath(".//button[@name='submit.addToCart']");
			List<WebElement> addToCartListElement = product.findElements(addToCartLocator);
			WebElement addToCartButton = null;
			if (addToCartListElement.size() > 0) {
				addToCartButton = addToCartListElement.get(0);
			}
			Product productPOJO = new Product(productName, productPrice, addToCartButton, productLinkElement);
			productPOJOlist.add(productPOJO);
		}
		productPOJOlist.forEach(i -> System.out.println(i));
		productPOJOlist.get(0).getProductLink().click();

		String parentHandle = wd.getWindowHandle();
		System.out.println(parentHandle);
		Set<String> allwindowHandles = wd.getWindowHandles();
		String childHandle = null;
		for (String handle : allwindowHandles) {
			if (!handle.equalsIgnoreCase(parentHandle)) {
				childHandle = handle;
			}
		}
		System.out.println(allwindowHandles);
		System.out.println(childHandle);
		wd.switchTo().window(childHandle);
		By addToCartLocator = By.xpath("//div[@id='newAccordionRow_0']//input[@id='add-to-cart-button']");
		WebElement addToCart = wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartLocator));
		addToCart.click();
	}

}

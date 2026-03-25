package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class Categories {
	
	protected WebDriver driver;
	private ActionsUtils actionsUtils;
	
	public Categories(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		actionsUtils = new ActionsUtils(driver);
		
	}
	@FindBy(xpath = "//a[@class='categories-button-active']")
	private WebElement all_Categories;
	
	@FindBy(xpath = "//a[normalize-space()='Capsules']")
	private WebElement Capsules;
	
	@FindBy(xpath = "//a[normalize-space()='Tinctures']")
	private WebElement Tinctures;
	
	@FindBy(xpath = "//a[normalize-space()='Topicals']")
	private WebElement Topicals;
	
	
	public void CheckAllCategory() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		Thread.sleep(5000);
		actionsUtils.moveToAndClick(all_Categories, Capsules);
		System.out.println("Capsule clicked");
		List<WebElement> productsElement = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("a[class='text-dark text-decoration-none hover-text-warning']")));
		System.out.println("Total products found: " + productsElement.size());
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(all_Categories, Tinctures);
		productsElement = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("a[class='text-dark text-decoration-none hover-text-warning']")));
		System.out.println("Total products found: " + productsElement.size());
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(all_Categories, Topicals);
		productsElement = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("a[class='text-dark text-decoration-none hover-text-warning']")));
		System.out.println("Total products found: " + productsElement.size());
		driver.navigate().back();
		
	}
	
	
}
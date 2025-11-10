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
	
	@FindBy(xpath = "//a[normalize-space()='D8FLIGHT']")
	private WebElement D8FLIGHT;
	
	@FindBy(xpath = "//a[normalize-space()='HITTZY']")
	private WebElement HITTZY;
	
	@FindBy(xpath = "//a[normalize-space()='PETS BOTANICALS']")
	private WebElement PETS_BOTANICALS;
	
	@FindBy(xpath = "//a[normalize-space()='THINK BOTANICALS']")
	private WebElement THINK_BOTANICALS;
	
	@FindBy(xpath = "//a[normalize-space()='ZIO']")
	private WebElement ZIO;
	
	@FindBy(xpath = "//a[normalize-space()='SWEET-MARY']")
	private WebElement SWEET_MARY;
	
	
	public void CheckAllCategory() throws InterruptedException {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		actionsUtils.moveToAndClick(all_Categories, D8FLIGHT);
		List<WebElement> products =  driver.findElements(By.cssSelector("a[class=\"text-muted text-decoration-none hover-text-warning\"]"));
		System.out.println("Total products found: " + products.size());
		Thread.sleep(6000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(all_Categories, HITTZY);
		products =  driver.findElements(By.cssSelector("a[class=\"text-muted text-decoration-none hover-text-warning\"]"));
		System.out.println("Total products found: " + products.size());
		Thread.sleep(6000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(all_Categories, PETS_BOTANICALS);
		products =  driver.findElements(By.cssSelector("a[class=\"text-muted text-decoration-none hover-text-warning\"]"));
		System.out.println("Total products found: " + products.size());
		Thread.sleep(6000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(all_Categories, THINK_BOTANICALS);
		products =  driver.findElements(By.cssSelector("a[class=\"text-muted text-decoration-none hover-text-warning\"]"));
		System.out.println("Total products found: " + products.size());
		Thread.sleep(6000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(all_Categories, ZIO);
		products =  driver.findElements(By.cssSelector("a[class=\"text-muted text-decoration-none hover-text-warning\"]"));
		System.out.println("Total products found: " + products.size());
		Thread.sleep(6000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(all_Categories, SWEET_MARY);
		products =  driver.findElements(By.cssSelector("a[class=\"text-muted text-decoration-none hover-text-warning\"]"));
		System.out.println("Total products found: " + products.size());
		Thread.sleep(6000);
		driver.navigate().back();
		
		
	}
	
	
}
package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.ActionsUtils;

public class D8ThinkPetPages {
	
	protected WebDriver driver;
	private ActionsUtils actionsUtils;
	private WebDriverWait wait;
	
	public D8ThinkPetPages(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
		actionsUtils = new ActionsUtils(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
	}
	
	@FindBy(xpath = "//li[@class='position-static']//a[contains(text(),'D8 Flight')]")
	private WebElement d8flightElement;
	
	@FindBy(xpath = "(//p[@class='btn btn-xs bg-dark m-0'])[1]")
	private WebElement shopNow;
	
	@FindBy(xpath = "(//button[@class='btn text-white mt-1 d-flex align-items-center justify-content-start'][normalize-space()='SHOP NOW'])[1]")
	private WebElement shopGummies;
	
	@FindBy(xpath = "(//button[contains(@class,'btn text-white mt-1 d-flex align-items-center justify-content-start')][normalize-space()='SHOP NOW'])[2]")
	private WebElement shopDoobies;
	
	@FindBy(xpath = "(//button[contains(@class,'btn text-white mt-1 d-flex align-items-center justify-content-start')][normalize-space()='SHOP NOW'])[3]")
	private WebElement shopDispo;
	
	@FindBy(xpath = "(//button[contains(@class,'btn text-white mt-1 d-flex align-items-center justify-content-start')][normalize-space()='SHOP NOW'])[4]")
	private WebElement shopSyrup;
	
	@FindBy(xpath = "(//button[contains(@class,'btn text-white mt-1 d-flex align-items-center justify-content-start')][normalize-space()='SHOP NOW'])[5]")
	private WebElement shopPrimiumSyrup;
	
	@FindBy(xpath = "(//button[contains(@class,'btn text-white mt-1 d-flex align-items-center justify-content-start')][normalize-space()='SHOP NOW'])[6]")
	private WebElement shopHitterSyrup;
	
	@FindBy(xpath = "(//button[contains(@class,'btn text-white d-flex align-items-center')])[1]")
	private WebElement shopD8flight;
	
	@FindBy(xpath = "(//p[@class='card-text mb-1'])[1]")
	private WebElement prod1;
	
	@FindBy(xpath = "(//p[@class='card-text mb-1'])[2]")
	private WebElement prod2;
	
	@FindBy(xpath = "(//p[@class='card-text mb-1'])[3]")
	private WebElement prod3;
	
	@FindBy(xpath = "(//p[@class='card-text mb-1'])[4]")
	private WebElement prod4;
	
	@FindBy(css = "div[class=\"product-category mt-5\"]")
	private WebElement productsElement;
	
	
	public void D8Flight() throws InterruptedException {
		
		driver.get("https://dailydosegoods.com/d8Flight-page");
		
		actionsUtils.click(shopNow);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(shopGummies, shopGummies);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(shopDoobies, shopDoobies);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(shopDispo, shopDispo);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(shopSyrup, shopSyrup);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(shopPrimiumSyrup, shopPrimiumSyrup);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(shopHitterSyrup, shopHitterSyrup);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(shopD8flight, shopD8flight);
		Thread.sleep(2000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(prod1, prod1);
		Thread.sleep(4000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(prod2, prod2);
		Thread.sleep(4000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(prod3, prod3);
		Thread.sleep(4000);
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(prod4, prod4);
		Thread.sleep(4000);
		driver.navigate().back();
		
	}
	
	@FindBy(xpath = "//li[@class='position-static']//a[contains(text(),'Think Botanicals')]")
	private WebElement thinkElement;
	
	@FindBy(css = "p[class=\"btn btn-xs bg-dark m-0\"]")
	private WebElement shopThink;
	
	@FindBy(css = "a[class='btn text-white mt-5 ']")
	private WebElement discoverThink;
	
	@FindBy(xpath = "(//button[@class='btn text-white mt-1 d-flex align-items-center justify-content-start'][normalize-space()='SHOP NOW'])[1]")
	private WebElement featuredProds;
	
	@FindBy(xpath = "(//button[@class='btn text-white mt-1 d-flex align-items-center justify-content-start'][normalize-space()='SHOP NOW'])[2]")
	private WebElement premiumBotaProds;
	
	@FindBy(xpath = "(//h2[@class='card-title'])[1]")
	private WebElement cate1;

	@FindBy(xpath = "(//h2[@class='card-title'])[2]")
	private WebElement cate2;
	
	@FindBy(xpath = "(//h2[@class='card-title'])[3]")
	private WebElement cate3;
	
	public void ThinkBotanicals() throws InterruptedException {
		
		driver.get("https://dailydosegoods.com/thinkbotanicals-page");
		
		actionsUtils.click(shopThink);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(discoverThink, discoverThink);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(featuredProds, featuredProds);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(cate1, cate1);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(cate2, cate2);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(cate3, cate3);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(premiumBotaProds, premiumBotaProds);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		
	}
	
	
	@FindBy(xpath = "(//a[contains(text(),\"Pet's Botanicals\")])[1]")
	private WebElement petElement;
	
	@FindBy(xpath = "//p[@class='btn btn-xs bg-dark m-0']")
	private WebElement shopPetbot;
	
	@FindBy(xpath = "(//button[normalize-space()='SHOP NOW'])[1]")
	private WebElement petFeaturedProd;
	
	@FindBy(xpath = "(//div[@class=\"card\"])[1]")
	private WebElement petTincture;
	
	@FindBy(xpath = "(//div[@class=\"card\"])[1]")
	private WebElement petCapsules;
	
	@FindBy(xpath = "(//div[@class=\"card\"])[1]")
	private WebElement petTopicals;
	
	public void Petbotanical() throws InterruptedException {
		driver.get("https://dailydosegoods.com/petsbotanicals-page");
		
		actionsUtils.click(shopPetbot);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(petFeaturedProd, petFeaturedProd);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(petFeaturedProd, petFeaturedProd);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(petTincture, petTincture);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(petCapsules, petCapsules);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
		actionsUtils.moveToAndClick(petTopicals, petTopicals);
		wait.until(ExpectedConditions.visibilityOf(productsElement));
		driver.navigate().back();
		
	}
	

}

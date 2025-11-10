package TestCase;

import org.testng.annotations.Test;

import BaseTest.Base;
import Pages.D8ThinkPetPages;

public class D8ThinkPetPages_Test extends Base{

	D8ThinkPetPages multipage;
	
	@Test
	public void diflight() throws InterruptedException {
		multipage = new D8ThinkPetPages(driver);
		multipage.D8Flight();
	}
	
	@Test
	public void ThinkBotanicals() throws InterruptedException {
		multipage = new D8ThinkPetPages(driver);
		multipage.ThinkBotanicals();
	}
	
	@Test
	public void Petbotanical() throws InterruptedException {
		multipage = new D8ThinkPetPages(driver);
		multipage.Petbotanical();
	}
	
}

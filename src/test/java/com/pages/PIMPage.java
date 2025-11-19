package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage {
	private WebDriver driver;

	private By PIMMenu = By.xpath("//a[@href='/web/index.php/pim/viewPimModule']");
	private By EmployeeName = By.xpath("//*[contains(@class, 'oxd-userdropdown-name')]");
//	private By EmployeeId = ;

	public PIMPage(WebDriver driver) {
		this.driver = driver;
	}

	public void navigateToPIMModule() {
		driver.findElement(PIMMenu).click();
	}
}

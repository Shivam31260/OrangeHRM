package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.base.*;

public class LeavePage extends BasePage{

	// Locators
	@FindBy(xpath="//span[text()='Leave']")
	private WebElement leave;

	@FindBy(xpath="//input[contains(@class, 'oxd-input') and contains(@class, 'oxd-input--active')]")
	private WebElement from_date;




	public void navigateToLeaveModule() {
		click(leave);
	}
	public void From_date() {
		
		clear(from_date);
		type(from_date,"2025-01-05");

	}

}

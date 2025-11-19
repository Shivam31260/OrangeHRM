package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.base.*;

public class AdminPage extends BasePage{


    // Locators
    
    @FindBy(xpath="//*[contains(@class, 'oxd-main-menu-item')]")
    private WebElement adminMenu;
    
    @FindBy(xpath="//label[text()='Username']/following::input[1]")
    private WebElement usernameField;
    
    @FindBy(xpath="//label[text()='User Role']/following::div[contains(@class, 'oxd-select-text')]")
    private WebElement roleDropdown;
    
    @FindBy(xpath="//label[text()='Status']/following::div[contains(@class, 'oxd-select-text')]")
    private WebElement statusDropdown;
    
    @FindBy(xpath="//label[text()='Employee Name']/following::input[1]")
    private WebElement employeeNameField;
    
    @FindBy(xpath="//div[@role='listbox']//div[contains(@class, 'oxd-autocomplete-option')]")
    private WebElement firstSuggestion;
    
    @FindBy(xpath="//*[contains(@class, 'oxd-button--secondary')]")
    private WebElement searchButton;
    
    @FindBy(xpath="//div[contains(@class, 'oxd-table-card')]")
    private WebElement resultCard;
    


    // Actions
    public void navigateToAdminModule() {
//        driver.findElement(adminMenu).click();
        click(adminMenu); 
    }

    public void enterUsername(String username) {
//        WebElement field = driver.findElement(usernameField);
//        field.click();
//        field.sendKeys(username);
        click(usernameField); 
        type(usernameField, username); 
    }

    public void selectUserRole(String role) {
    	click(roleDropdown);
        WebElement options = driver.findElement(By.xpath("//div[@role='listbox']//span[text()='" + role + "']"));
        click(options);

    }

    public void enterEmployeeName(String name) throws InterruptedException {
//        WebElement field = driver.findElement(employeeNameField);
//        field.click();
//        field.sendKeys(name);
        click(employeeNameField);
        type(employeeNameField,name);
        Thread.sleep(2000); // Optional: replace with WebDriverWait
        click(firstSuggestion);
    }

    public void selectStatus(String status) {
    	click(statusDropdown);
        WebElement options = driver.findElement(By.xpath("//div[@role='listbox']//span[text()='" + status + "']"));
        click(options);

    }

    public void clickSearch() {
        click(searchButton);
    }

    public boolean isResultDisplayed() {
        String result= getText(resultCard);
        if(!result.isEmpty()) {return true;}
        return false;
    }
}
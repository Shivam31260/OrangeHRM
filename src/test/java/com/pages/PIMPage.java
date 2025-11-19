package com.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.base.*;

public class PIMPage extends BasePage{

    // Navigation
    @FindBy(xpath="//a[@href='/web/index.php/pim/viewPimModule']")
    private WebElement PIMMenu;
    
    // Search form fields
    
    @FindBy(xpath="//label[text()='Employee Name']/following::input[1]")
    private WebElement employeeNameField;
    
    @FindBy(xpath="//label[text()='Employee Id']/following::input[1]")
    private WebElement employeeIdField;
    
    @FindBy(xpath="//label[text()='Employment Status']/following::div[contains(@class, 'oxd-select-text')]")
    private WebElement employmentStatusDropdown;
    
    @FindBy(xpath="//label[text()='Job Title']/following::div[contains(@class, 'oxd-select-text')]")
    private WebElement jobTitleDropdown;
    
    @FindBy(xpath="//div[@role='listbox']//div[contains(@class, 'oxd-autocomplete-option')]")
    private WebElement firstSuggestion;
    
    private By getDropdownOption(String value) {
        return By.xpath("//div[@role='listbox']//span[text()='" + value + "']");
    }
    
    @FindBy(xpath="//button[@type='submit']")
    private WebElement searchButton;
    
    @FindBy(xpath="//div[contains(@class, 'oxd-table-card')]")
    private WebElement resultCard;
    


    public void navigateToPIMModule() {
        click(PIMMenu);
    }

    public void enterEmployeeName(String name) throws InterruptedException {
        click(employeeNameField);
        type(employeeNameField, name); 
        Thread.sleep(2000);
        click(firstSuggestion);
    }

    public void enterEmployeeId(String id) {
        click(employeeIdField); 
        type(employeeIdField, id); 
    }

    public void selectEmploymentStatus(String status) {
        click(employmentStatusDropdown);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(getDropdownOption(status)));
        click(option);
    }


    public void selectJobTitle(String title) {
        click(jobTitleDropdown); 
        WebElement options = driver.findElement(getDropdownOption(title));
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
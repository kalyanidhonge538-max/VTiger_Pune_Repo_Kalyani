package com.clientName.VTiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Productpage {

	public void ProductPage(WebDriver driver) {
		PageFactory.initElements(this, driver);

	}
     @FindBy()
}

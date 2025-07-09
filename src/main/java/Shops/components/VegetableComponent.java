package Shops.components;

import Shops.enums.Vegetable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class VegetableComponent {

    WebDriver driver;
    public Vegetable vegetable;
    public VegetableComponent(WebDriver driver, Vegetable vegetable){
        this.driver = driver;
        this.vegetable = vegetable;
        PageFactory.initElements(driver, this);


    }

    public void clickToAddProduct(int amountToAdd){
        for (int i = 0; i < amountToAdd; i++) {
            driver.findElement(By.xpath(
                    "//*[text()='" + vegetable.productName + "']//ancestor::*[contains(@id,'min-height-product')]//*[contains(@class,'focus-item btn-acc plus no-select')]")).click();

        }
    }
    public String checkAmount(){
        return driver.findElement(By.xpath(


                "//*[text()='מלפפון']//ancestor::*[contains(@class,'min-height-product')]//*[contains(@class, 'num-span')]")).getText();

    }


    //*[text()='מלפפון']//ancestor::*[contains(@id,'min-height-product')]
    //*[text()='מלפפון']//ancestor::*[contains(@id,'min-height-product')]//*[contains(@class,'focus-item btn-acc plus no-select')]
}

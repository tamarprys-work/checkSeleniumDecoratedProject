package Shops.pageObjects;

import Shops.components.VegetableComponent;
import Shops.enums.Vegetable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import javax.swing.text.DefaultFormatterFactory;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

public class HomePage {

    WebDriver driver;

    List<VegetableComponent> vegetableComponentList;
    public HomePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);

        vegetableComponentList = new ArrayList<>();
        vegetableComponentList.add(new VegetableComponent(driver, Vegetable.CUCUMBER));
        vegetableComponentList.add(new VegetableComponent(driver, Vegetable.TOMATO));


    }

    public List<VegetableComponent> getVegetableComponentList() {
        return vegetableComponentList;
    }

    //*[text()='מלפפון']//ancestor::*[contains(@id,'min-height-product')]


}

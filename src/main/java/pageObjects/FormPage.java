package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FormPage {

    WebDriver driver;

    @FindBy(id = "userEmail")
    public WebElement userEmail;

    @FindBy(id =  "userNumber")
    public WebElement mobileNumber;

    // //*[@class='btn btn-primary']


    // id
    // class name
    // xpath
    // contains
    // following-sibling
    // ancestor
    // //*[contains(@placeholder,'תחנת מוצא')]//following-sibling::*

    //
    ////*[@id="app"]/div/div/div/div[2]/div[2]/h1


    public  FormPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getMobileNumberPlaceHolder(){
        return mobileNumber.getAttribute("placeholder");
    }


}

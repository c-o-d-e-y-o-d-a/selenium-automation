package utils;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
//
//public class ElementFetch {
//
//    public WebElement getWebElement(String identifierType, String identifierValue){
//        switch (identifierType){
//            case "XPATH":
//                return BaseTest.getDriver().findElement(By.xpath(identifierValue));
//
//            case "CSS":
//                return BaseTest.getDriver().findElement(By.cssSelector(identifierValue));
//
//            case "ID":
//                return BaseTest.getDriver().findElement(By.id(identifierValue));
//
//            case "NAME":
//                return BaseTest.getDriver().findElement(By.name(identifierValue));
//
//            case "TAGNAME":
//                return BaseTest.getDriver().findElement(By.tagName(identifierValue));
//
//            default:
//                return null;
//        }
//
//    }
//
//    public List<WebElement> getWebElements(String identifierType, String identifierValue){
//        switch (identifierType){
//            case "XPATH":
//                return BaseTest.getDriver().findElements(By.xpath(identifierValue));
//
//            case "CSS":
//                return BaseTest.getDriver().findElements(By.cssSelector(identifierValue));
//
//            case "ID":
//                return BaseTest.getDriver().findElements(By.id(identifierValue));
//
//            case "NAME":
//                return BaseTest.getDriver().findElements(By.name(identifierValue));
//
//            case "TAGNAME":
//                return BaseTest.getDriver().findElements(By.tagName(identifierValue));
//
//            default:
//                return null;
//        }
//
//    }
//}


public class ElementFetch {

    public WebElement waitAndGet(String type, String value) {
        By by = getBy(type, value);
        return BaseTest.getWait()
                .until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public WebElement getWebElement(String type, String value) {
        return BaseTest.getDriver().findElement(getBy(type, value));
    }

    private By getBy(String type, String value) {
        switch (type) {
            case "XPATH": return By.xpath(value);
            case "CSS": return By.cssSelector(value);
            case "ID": return By.id(value);
            case "NAME": return By.name(value);
            case "TAGNAME": return By.tagName(value);
            default: throw new RuntimeException("Invalid locator type: " + type);
        }
    }
}

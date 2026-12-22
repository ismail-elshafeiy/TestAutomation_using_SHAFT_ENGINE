package examples.gui.web;

import com.shaft.driver.SHAFT;
import com.shaft.enums.internal.ClipboardAction;
import io.qameta.allure.*;
import jdk.jfr.Description;
import jdk.jfr.Label;
import org.openqa.selenium.By;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

//@Listeners(ChainTestListener.class)

@Epic("Element Actions")
public class ElementActions_Test extends BaseTests {

    //public SHAFT.GUI.WebDriver driver;
    public ThreadLocal<SHAFT.TestData.EXCEL> excelReader = new ThreadLocal<>();
    public ThreadLocal<SHAFT.TestData.JSON> jsonReader = new ThreadLocal<>();
    @Owner("Ismail Elshafeiy")
    @Severity(SeverityLevel.CRITICAL)
    @Label("Label 1 for Click")
    @Feature("Click")
    @Story("As a user, I want to be able to click on an element so that I can interact with it.")
    @Test (description ="""
             Using Actions Class to perform a Click on element and Hold it
             	then goes to specific location or and Release the Hold button
            	Mainly used in horizontal bars , Draw something in Canvas
            """)
    public void ClickAndHoldByLocator() {
        driver.get().browser().navigateToURL("https://the-internet.herokuapp.com/horizontal_slider");
        driver.get().element().clickAndHold(By.xpath("//input[@type='range']"));
    }
    @Owner("Ismail Elshafeiy 2")
    @Severity(SeverityLevel.BLOCKER)
    @Label("Label 1 for Hover")
    @Feature("Hover")
    @Story("As a user, I want to be able to hover on an element so that I can see the hidden elements.")
    @Test
    public void hoverAndHoverThenClick() {
        List<By> hoverLocators = new ArrayList<By>();
        By car = By.linkText("Car");
        hoverLocators.add(By.linkText("Popular Toys"));
        hoverLocators.add(By.xpath("//a[contains(text(),'Video Games ') ] "));
        driver.get().browser().navigateToURL("https://phppot.com/demo/multilevel-dropdown-menu-with-pure-css/");
        driver.get().element().hoverAndClick(hoverLocators, car);
    }

    @Test
    public void DoubleClick() {
        By box = By.id("message");
        driver.get().browser().navigateToURL("http://cookbook.seleniumacademy.com/DoubleClickDemo.html");
        driver.get().element().get().cssValue(box, "background-color");
        driver.get().verifyThat().element(box)
                .cssProperty("background-color").isEqualTo("rgba(0, 0, 255, 1)");
        driver.get().element().doubleClick(box);
        driver.get().verifyThat().element(box)
                .cssProperty("background-color").isEqualTo("rgba(255, 255, 0, 1)");
    }

    @Test
    public void dragAndDropByOffset() {
        driver.get().browser().navigateToURL("https://jqueryui.com/resources/demos/droppable/default.html");
        By sourceElement = By.id("draggable");    // Locator to the element you want to drag
        int xPos = 180;
        int yPos = 30;
        driver.get().element().dragAndDropByOffset(sourceElement, xPos, yPos);
    }

    @Test
    public void dragAndDropByLocator() {
        driver.get().browser().navigateToURL("https://jqueryui.com/resources/demos/droppable/default.html");
        By source = By.id("draggable");
        By target = By.id("droppable");
        driver.get().element().dragAndDrop(source, target);
    }

//    @Test
//    public void getValueOfElement() {
//        driver.get().browser().navigateToURL("https://www.google.com/");
//        //The locator to your element
//        By googleSearchBox = By.cssSelector(".gLFyf.gsfi");
//        //get the value of the 'name' attribute
//       // String elementName = driver.get().element().getAttribute(googleSearchBox, "name");
//       // System.out.println("The name attribute of the element is: " + elementName);
//        driver.get().element().getCSSProperty(googleSearchBox, "width");
//        driver.get().element().getCSSProperty(googleSearchBox, "color");
//        driver.get().element().getCSSProperty(googleSearchBox, "font-size");
//        driver.get().element().getCSSProperty(googleSearchBox, "font-family");
//        driver.get().element().getCSSProperty(googleSearchBox, "font-weight");
//        driver.get().element().getCSSProperty(googleSearchBox, "font-style");
//        driver.get().element().getCSSProperty(googleSearchBox, "text-decoration");
//        driver.get().element().getCSSProperty(googleSearchBox, "text-align");
//        driver.get().element().getCSSProperty(googleSearchBox, "text-indent");
//        driver.get().browser().getWindowSize();
//    }


    @Test
    void clipboardActions() {
        By textField = By.id("tinymce");
        By textIFrame = By.id("mce_0_ifr");
        driver.get().browser().navigateToURL("https://the-internet.herokuapp.com/tinymce");
        // switch focus to IFrame containing the text field
        driver.get().element().switchToIframe(textIFrame);
        //append text to the end
        driver.get().element().typeAppend(textField, "this is added text");
        // copy the whole paragraph
        driver.get().element().clipboard().copyAll(textField);
        //replace original text using type
        driver.get().element().type(textField, "new text that overrides old content , ");
        //paste previously copied paragraph
        driver.get().element().clipboard().paste(textField);
    }

    @Test
    public void selectDropDown() {
        By dropDown = By.id("dropdown");
        driver.get().browser().navigateToURL("https://the-internet.herokuapp.com/dropdown");
        driver.get().element().select(dropDown, "Option 1");
        driver.get().element().waitUntil(ExpectedConditions.visibilityOfElementLocated(dropDown));
        driver.get().element().select(dropDown, "Option 2");
    }
}


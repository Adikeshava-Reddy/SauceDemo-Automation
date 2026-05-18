package com.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sauce_demo {

    public static void main(String[] args) throws InterruptedException {

      
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

    
        driver.get("https://sauce-demo.myshopify.com/");

     
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(@href,'/account/login')]")
        )).click();

        
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("customer_email")
        )).sendKeys("standard_user1@gmail.com");

     
        driver.findElement(By.id("customer_password"))
                .sendKeys("Test@123");

     
        driver.findElement(By.xpath("//input[@value='Sign In']"))
                .click();
driver.findElement(By.id("search-field"))
                .click();
Thread.sleep(1000);
       
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("search-field")
        )).sendKeys("jacket");


        driver.findElement(By.id("search-submit")).click();


WebElement firstItem = wait.until(
        ExpectedConditions.elementToBeClickable(
                By.xpath("(//a[contains(@href,'/products/')])[1]")
        )
);

firstItem.click();

      
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add")
        )).click();

        Thread.sleep(3000);

       
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a.checkout")
        )).click();

        Thread.sleep(5000);

       
        js.executeScript("window.scrollBy(0,700)");

        Thread.sleep(2000);

      
        WebElement ProccedToCheckout =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.id("checkout")
                ));

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
               ProccedToCheckout
        );

        Thread.sleep(2000);

       ProccedToCheckout.click();

      

        Thread.sleep(8000);


WebElement email = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
                By.id("email")
        )
);



email.sendKeys("standard_user1@gmail.com");


driver.findElement(By.name("firstName"))
        .sendKeys("Adi");


driver.findElement(By.name("lastName"))
        .sendKeys("Kumar");


driver.findElement(By.name("address1"))
        .sendKeys("Hyderabad");


driver.findElement(By.name("city"))
        .sendKeys("Hyderabad");


driver.findElement(By.name("postalCode"))
        .sendKeys("515511");


driver.findElement(By.name("phone"))
        .sendKeys("9876543210");

Thread.sleep(3000);


Select country = new Select(
        driver.findElement(By.name("countryCode"))
);

country.selectByVisibleText("India");

Thread.sleep(2000);


Select state = new Select(
        driver.findElement(By.name("zone"))
);

state.selectByIndex(1);

Thread.sleep(3000);

js.executeScript("window.scrollBy(0,1200)");

Thread.sleep(5000);




WebElement cardFrame = driver.findElement(
        By.xpath("//iframe[contains(@name,'card-fields-number')]")
);

driver.switchTo().frame(cardFrame);

driver.findElement(By.name("number"))
        .sendKeys("4242424242424242");

driver.switchTo().defaultContent();

Thread.sleep(2000);


WebElement expiryFrame = driver.findElement(
        By.xpath("//iframe[contains(@name,'card-fields-expiry')]")
);

driver.switchTo().frame(expiryFrame);

WebElement expiryField =
        driver.findElement(By.name("expiry"));

expiryField.click();



expiryField.sendKeys("12");

Thread.sleep(1000);

expiryField.sendKeys("28");



driver.switchTo().defaultContent();

Thread.sleep(2000);





WebElement cvvFrame = driver.findElement(
        By.xpath("//iframe[contains(@name,'card-fields-verification_value')]")
);

driver.switchTo().frame(cvvFrame);

driver.findElement(By.name("verification_value"))
        .sendKeys("123");

driver.switchTo().defaultContent();

Thread.sleep(2000);




WebElement payNow = driver.findElement(
        By.xpath("//button[contains(.,'Pay now')]")
);

js.executeScript(
        "arguments[0].scrollIntoView(true);",
        payNow
);

Thread.sleep(3000);


js.executeScript("arguments[0].click();", payNow);

Thread.sleep(8000);


driver.quit();
      
    }
}
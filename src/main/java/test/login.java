package test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.options.BaseOptions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;

public class login {

    private AndroidDriver driver;

    static String name = "Fadhil-Sawit";
    static String email = "fadhilsawit@gmail.com";
    static String password = "Sawit123#";

    @BeforeEach
    public void setUp() throws MalformedURLException {
        var options = new BaseOptions()
                .amend("appium:automationName", "UiAutomator2")
                .amend("appium:platformName", "Android")
                .amend("appium:platformVersion", "5.0.2")
                .amend("appium:deviceName", "emulator-5554")
                .amend("appium:app", "D:\\Code\\Test\\Pintu\\TestPintu\\src\\test\\resources\\app\\Sample Android App - Login Tes_4.0_APKPure.apk")
                .amend("appium:newCommandTimeout", 3600)
                .amend("appium:connectHardwareKeyboard", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    /*@BeforeTest
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setDeviceName("JFK7A6L7OZUC8PXG");  // Replace with your emulator/device name

        options.setAppPackage("io.appium.android.apis");  // Package name of the app
        options.setAppActivity("io.appium.android.apis.ApiDemos");  // Main activity of the app

        String appiumServerURL = "http://127.0.0.1:4723";

        driver = new AndroidDriver(new URL(appiumServerURL), options);

        WebElement appScreen = driver.findElement(AppiumBy.accessibilityId("Login Register"));

        appScreen.click();
    }*/
    //Use if you want to open app without install

    @Test
    public void positiveCaseLogin() {
        driver.findElement(By.id("com.loginmodule.learning:id/textInputEditTextEmail")).sendKeys(name);
        driver.findElement(By.id("com.loginmodule.learning:id/textInputEditTextPassword")).sendKeys(name);
        driver.findElement(By.id("com.loginmodule.learning:id/appCompatButtonLogin")).click();

        WebElement rxBtn = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Android NewLine Learning\"]"));
        WebElement emailFront = driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.loginmodule.learning:id/textViewName\" and @text=\"fadhilpintu@gmail.com\"]"));
        Assert.assertTrue(rxBtn.isDisplayed());
        Assert.assertTrue(emailFront.isDisplayed());

        WebElement nameElement = driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.loginmodule.learning:id/textViewName\" and @text=\"Fadhil-Pintu\"]"));
        String names = nameElement.getText();
        Assert.assertTrue(nameElement.isDisplayed());
        Assert.assertEquals(name, names);

        WebElement emailElement = driver.findElement(By.id("com.loginmodule.learning:id/textViewEmail"));
        String emails = emailElement.getText();
        Assert.assertTrue(emailElement.isDisplayed());
        Assert.assertEquals(email, emails);

        WebElement passElement = driver.findElement(By.id("com.loginmodule.learning:id/textViewPassword"));
        String pass = passElement.getText();
        Assert.assertTrue(passElement.isDisplayed());
        Assert.assertEquals(password, pass);
    }

    @Test
    public void negativeCaseLogin() {
        System.out.println("Case Negative 1: Email false");
        driver.findElement(By.id("com.loginmodule.learning:id/textInputEditTextEmail")).sendKeys("fadhil");
        driver.findElement(By.id("com.loginmodule.learning:id/textInputEditTextPassword")).sendKeys(name);
        driver.findElement(By.id("com.loginmodule.learning:id/appCompatButtonLogin")).click();

        WebElement rxBtn = driver.findElement(By.xpath("//android.widget.TextView[@text=\"Enter Valid Email\"]"));
        Assert.assertTrue(rxBtn.isDisplayed());
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}

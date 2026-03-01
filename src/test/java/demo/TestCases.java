package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;
import demo.wrappers.Wrappers;

public class TestCases {
    static ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    @Test
    public static void testCase01() {
        String url="https://forms.gle/wjPkzeSEk1CM7KgGA";
        Wrappers.get(driver, url);

        // Entering name
        WebElement nameElement=Wrappers.findElement(driver, By.xpath("//div[@id='i1']/../../../div[2]//input"));
        Wrappers.advancedWait(driver, 30, ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='i1']/../../../div[2]//input")));
        Wrappers.sendKeys(nameElement, "Crio Learner");

        // Entering reason
        WebElement reasonElement=Wrappers.findElement(driver, By.cssSelector("textarea.KHxj8b.tL9Q4c"));
        Long epochTime=System.currentTimeMillis();
        Wrappers.sendKeys(reasonElement, "I want to be the best QA Engineer! "+epochTime);

        // Selecting experience radio button
        WebElement experienceElement=Wrappers.findElement(driver, By.id("i19"));
        Wrappers.click(experienceElement);

        // Selecting 3 skills checkbox
        List<WebElement> skillsList=Wrappers.findElements(driver, By.cssSelector("div[role='list'] div[role='list'] div[role='listitem'] div[id^='i']"));
        for(int i=0;i<4;i++) {
            if(i==0 || i==1 || i==3)
                Wrappers.click(skillsList.get(i));
        }

        // Selecting Mr salutation from the dropdown
        WebElement salutationDropdown=Wrappers.findElement(driver, By.xpath("(//div[@role='listbox'])[1]"));
        Wrappers.click(salutationDropdown);
        Wrappers.advancedWait(driver, 30, ExpectedConditions.attributeToBe(salutationDropdown, "aria-expanded", "true"));
        WebElement mrElement=Wrappers.findElement(driver, By.xpath("//div[@role='option']//span[@class='vRMGwf oJeWuf'][normalize-space()='Mr']"));
        Wrappers.click(mrElement);

        // Calculating 7 days ago date from today
        WebElement dateElement=Wrappers.findElement(driver, By.cssSelector("input[type='date']"));
        LocalDate currentDate=LocalDate.now();
        System.out.println("Today's Date"+currentDate);
        String sevenDaysAgoDate=currentDate.minusDays(7).format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        System.out.println("Date 7 Days Ago"+currentDate);
        Wrappers.sendKeys(dateElement, sevenDaysAgoDate);

        // Entering time as 07:30 am
        WebElement hrTimeElement=Wrappers.findElement(driver, By.cssSelector("input[aria-label='Hour']"));
        WebElement minTimeElement=Wrappers.findElement(driver, By.cssSelector("input[aria-label='Minute']"));
        Wrappers.sendKeys(hrTimeElement, "07");
        Wrappers.sendKeys(minTimeElement, "30");

        // Submitting the form
        WebElement submitButton=Wrappers.findElement(driver, By.xpath("//span[contains(text(),'Submit')]"));
        Wrappers.click(submitButton);
        Wrappers.advancedWait(driver, 30, ExpectedConditions.presenceOfElementLocated(By.linkText("Submit another response")));
        WebElement successMesssageElement=Wrappers.findElement(driver, By.xpath("//div[contains(text(), 'Thanks for your response')]"));
        System.out.println(successMesssageElement.getText());
    }
     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}
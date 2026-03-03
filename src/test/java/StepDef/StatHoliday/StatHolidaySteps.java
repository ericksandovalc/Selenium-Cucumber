package StepDef.StatHoliday;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class StatHolidaySteps {

    private WebDriver driver;
    private JavascriptExecutor js;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // Setup ChromeDriver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Given("I open the Stat Holiday Calculator page")
    public void i_open_the_stat_holiday_calculator_page() {
        driver.get("https://paymentevolution.com/StatHoliday");
    }

    @When("I accept the terms and conditions")
    public void i_accept_terms_and_conditions() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 1000);");

// Espera breve para que el scroll termine
        Thread.sleep(1000);

        WebElement termsCheckbox = wait.until(ExpectedConditions.elementToBeClickable(By.name("terms")));
        termsCheckbox.click();

        WebElement okButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-ok")));
        okButton.click();

       // WebElement okButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-ok")));

// Ahora hacer clic
       // okButton.click();

    }

    @When("I enter province {string}, holiday {string}, and gross wages {string}")
    public void i_enter_province_holiday_and_gross(String province, String holiday, String grossWages) throws InterruptedException {
        // Seleccionar provincia
        WebElement provinceDropdownElement = driver.findElement(By.id("dropdown_province"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", provinceDropdownElement);
        new Select(provinceDropdownElement).selectByVisibleText(province);
        Thread.sleep(1000);

        // Seleccionar feriado
        WebElement holidayDropdownElement = driver.findElement(By.id("dropdown_holiday"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", holidayDropdownElement);
        new Select(holidayDropdownElement).selectByValue(holiday);
        Thread.sleep(1000);


        // Manejo específico para Ontario
        if (province.equals("Ontario")) {
            WebElement regWeek = driver.findElement(By.id("numHours"));
            regWeek.clear();
            regWeek.sendKeys("2");

            WebElement earnings = driver.findElement(By.id("regEarnings"));
            earnings.clear();
            earnings.sendKeys(grossWages); // Puedes pasar distinto desde el feature

            WebElement vacation = driver.findElement(By.id("vacationEarnings"));
            vacation.clear();
            vacation.sendKeys("10");
        }

        // Manejo específico para Alberta
        else if (province.equals("Alberta")) {
            WebElement regWeek = driver.findElement(By.id("numHours"));
            regWeek.clear();
            regWeek.sendKeys("8");

            WebElement earnings = driver.findElement(By.id("regEarnings"));
            earnings.clear();
            earnings.sendKeys(grossWages); // También puedes personalizar este valor

            WebElement howdays = driver.findElement(By.id("howdays"));
            howdays.clear();
            howdays.sendKeys("10");
        }

        // Scroll al botón de enviar y clic
        WebElement submitButton = driver.findElement(By.id("submitUnverified1"));
        Thread.sleep(500);
        submitButton.click();
        Thread.sleep(2000);
    }

    @Then("I should see a calculated holiday pay")
    public void i_should_see_a_calculated_holiday_pay() throws InterruptedException {
        try {
            WebElement email = driver.findElement(By.id("emailInput"));
            email.sendKeys("samrin.zain@paymentevolution.com");
            driver.findElement(By.id("emailButton")).click();
        } catch (Exception e) {
            System.out.println("Email field not shown: " + e.getMessage());
        }

        Thread.sleep(3000);
        WebElement result = driver.findElement(By.id("totalStatHolidayPay2"));
        Assert.assertTrue(result.isDisplayed());
        System.out.println("Gross Holiday Pay: " + result.getText());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

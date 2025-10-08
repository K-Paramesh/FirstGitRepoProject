import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CC_mealPlan {

    ChromeDriver driver;
    screenshot ss;

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before Suite: Prepare environment.");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("Before Test: Group test preparations.");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Before Class: Launching browser.");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        ss = new screenshot();
    }

    @BeforeMethod
    public void beforeMethod() throws InterruptedException, IOException {
        System.out.println("Before Method: Navigating to login page and performing login.");
        driver.get("https://development.intelligotek.com/users/sign_in");
        Thread.sleep(2000);

        WebElement logo = driver.findElement(By.xpath("//div[@class='login-logo']"));
        if (logo.isDisplayed()) {
            System.out.println("Logo displayed.");
        }

        WebElement login_box = driver.findElement(By.xpath("//h3[text()='Login']"));
        if (login_box.isDisplayed()) {
            driver.findElement(By.xpath("//input[@id = 'user_login_name']")).sendKeys("real_cc");
            driver.findElement(By.xpath("//input[@id = 'user_password']")).sendKeys("password");
            driver.findElement(By.xpath("//input[@id = 'user_remember_me']")).click();
            driver.findElement(By.xpath("//input[@id = 'login-button']")).click();
            Thread.sleep(3000);
            System.out.println("Logged in successfully.");
            ss.getss("Dashboard", driver);
        }
    }

    @Test(priority = 1)
    public void createMealPlan() throws InterruptedException, IOException {
        System.out.println("Test 1: Creating meal plan.");

        driver.findElement(By.xpath("//li[normalize-space()='Meal Plan']")).click();
        Thread.sleep(2000);

        String meal_plan_url = "https://development.intelligotek.com/meal_plans";
        String current_mealplan_url = driver.getCurrentUrl();

        Assert.assertEquals(current_mealplan_url, meal_plan_url, "Meal Plan page did not open.");

        System.out.println("Meal Plan page launched.");
        ss.getss("MealPlanPage", driver);

        WebElement add_button = driver.findElement(By.xpath("//button[normalize-space()='Add']"));
        add_button.click();
        Thread.sleep(2000);

        WebElement residents_list = driver.findElement(By.xpath("//select[@id='meal_plan_senior_id']"));
        Select resident = new Select(residents_list);
        resident.selectByVisibleText("Bolt - 14");

        WebElement frequency = driver.findElement(By.xpath("//select[@id='frequency']"));
        Select reset_freq = new Select(frequency);
        reset_freq.selectByValue("Daily");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@id='total_count']")).sendKeys("5");

        WebElement meal_type = driver.findElement(By.xpath("//select[@id='meal_plan_type']"));
        Select mealPlan_type = new Select(meal_type);
        mealPlan_type.selectByValue("item");

        driver.findElement(By.xpath("//input[@id='meal_plan_timing_ids_']/ancestor::label[contains(normalize-space(),'Lunch')]")).click();
        driver.findElement(By.xpath("//input[@id='meal_plan_timing_ids_']/ancestor::label[contains(normalize-space(),'Brunch')]")).click();
        driver.findElement(By.xpath("//input[@id='meal_plan_timing_ids_']/ancestor::label[contains(normalize-space(),'Breakfast')]")).click();

        driver.findElement(By.xpath("//button[text()='Add Plan']")).click();
        System.out.println("Meal plan created.");
        Thread.sleep(5000);
    }

    @Test(priority = 2)
    public void editMealPlan() throws InterruptedException {
        System.out.println("Test 2: Editing meal plan.");

        driver.findElement(By.xpath("//a[@id='edit']")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String meal_plan_update_url = "https://development.intelligotek.com/meal_plans/724/edit/";
        String current_mealplan_update_url = driver.getCurrentUrl();

        Assert.assertEquals(current_mealplan_update_url, meal_plan_update_url, "Edit page did not open.");

        driver.findElement(By.xpath("//input[@id='total_count']")).sendKeys("10");

        WebElement meal_typee = driver.findElement(By.xpath("//select[@id='meal_plan_type']"));
        Select mealPlan_typee = new Select(meal_typee);
        mealPlan_typee.selectByValue("timing");

        driver.findElement(By.xpath("//button[text()='Update']")).click();
        System.out.println("Meal plan updated.");
        Thread.sleep(5000);
    }

    @Test(priority = 3)
    public void deleteMealPlan() throws InterruptedException {
        System.out.println("Test 3: Deleting meal plan.");

        driver.findElement(By.xpath("//a[@id='delete']")).click();
        Alert alert = driver.switchTo().alert();
        alert.accept();
        System.out.println("Meal plan deleted.");
        Thread.sleep(2000);
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("After Method: Test completed.");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("After Class: Closing browser.");
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterTest
    public void afterTest() {
        System.out.println("After Test: Group of tests completed.");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("After Suite: All tests done.");
    }
}

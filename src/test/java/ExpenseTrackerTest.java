
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import org.testng.Assert;
import org.testng.annotations.*;

public class ExpenseTrackerTest {

    WebDriver driver;

    // Open website before every test
    @BeforeMethod
    public void openWebsite() throws InterruptedException {

        driver = new ChromeDriver();

        driver.get("http://127.0.0.1:5500/web/index.html");

        driver.manage().window().maximize();

        Thread.sleep(2000);
        System.out.println("Website opened successfully!");
    }

    // Common method to enter expense details
    public void enterExpenseDetails(String name, String amount)
            throws InterruptedException {

        // Enter expense name
        driver.findElement(By.id("expenseName")).sendKeys(name);
        Thread.sleep(1000);

        // Enter amount
        driver.findElement(By.id("amount")).sendKeys(amount);
        Thread.sleep(1000);

        // Select category
        Select category = new Select(
            driver.findElement(By.id("category"))
        );
        category.selectByVisibleText("Food");
        Thread.sleep(1000);

        // Enter date
        driver.findElement(By.id("date")).sendKeys("21-12-2026");
        Thread.sleep(1000);

        // Select payment method
        Select payment = new Select(
            driver.findElement(By.id("payment"))
        );
        payment.selectByVisibleText("UPI");
        Thread.sleep(1000);
    }

    // TEST CASE 1: Add Expense
    @Test
    public void addExpenseTest() throws InterruptedException {

        enterExpenseDetails("Lunch", "150");

        // Click Add Expense button
        driver.findElement(By.id("submitBtn")).click();

        Thread.sleep(2000);

        // Verify expense name
        Assert.assertTrue(
            driver.findElement(By.xpath("//td[text()='Lunch']"))
                  .isDisplayed()
        );

        // Verify total amount
        Assert.assertEquals(
            driver.findElement(By.id("total")).getText(),
            "₹150.00"
        );

        System.out.println("Add Expense Test: Successful!");
    }

    // TEST CASE 2: Edit Expense
    @Test
    public void editExpenseTest() throws InterruptedException {

        // First add an expense
        enterExpenseDetails("Lunch", "150");

        driver.findElement(By.id("submitBtn")).click();

        Thread.sleep(2000);

        // Click Edit button for Lunch
        driver.findElement(
            By.xpath("//tr[td[text()='Lunch']]//button[text()='Edit']")
        ).click();

        Thread.sleep(2000);

        // Change expense name
        driver.findElement(By.id("expenseName"))
              .clear();

        driver.findElement(By.id("expenseName"))
              .sendKeys("Dinner");

        Thread.sleep(1500);

        // Click Update Expense button
        driver.findElement(By.id("submitBtn")).click();

        Thread.sleep(2000);

        // Verify updated expense
        Assert.assertTrue(
            driver.findElement(By.xpath("//td[text()='Dinner']"))
                  .isDisplayed()
        );

        System.out.println("Edit Expense Test: Successful!");
    }

    // TEST CASE 3: Delete Expense
    @Test
    public void deleteExpenseTest() throws InterruptedException {

        // First add an expense
        enterExpenseDetails("Lunch", "150");

        driver.findElement(By.id("submitBtn")).click();

        Thread.sleep(2000);

        // Click Delete button for Lunch
        driver.findElement(
            By.xpath("//tr[td[text()='Lunch']]//button[text()='Delete']")
        ).click();

        Thread.sleep(2000);

        // Verify expense is deleted
        Assert.assertEquals(
            driver.findElements(By.xpath("//td[text()='Lunch']")).size(),
            0
        );

        // Verify total becomes zero
        Assert.assertEquals(
            driver.findElement(By.id("total")).getText(),
            "₹0.00"
        );

        System.out.println("Delete Expense Test: Successful!");
    }

    // TEST CASE 4: Empty Expense Name Validation
    @Test
    public void emptyNameValidationTest() throws InterruptedException {

        // Leave expense name empty
        driver.findElement(By.id("amount")).sendKeys("150");

        Select category = new Select(
            driver.findElement(By.id("category"))
        );
        category.selectByVisibleText("Food");

        driver.findElement(By.id("date")).sendKeys("12-12-2026");

        Select payment = new Select(
            driver.findElement(By.id("payment"))
        );
        payment.selectByVisibleText("UPI");

        // Click Add Expense
        driver.findElement(By.id("submitBtn")).click();

        Thread.sleep(1500);

        // Verify validation message
        String message = driver.findElement(By.id("message")).getText();

        Assert.assertFalse(message.isEmpty());

        System.out.println("Empty Name Validation Test: Successful!");
    }

    // TEST CASE 5: Zero Amount Validation
    @Test
    public void zeroAmountValidationTest() throws InterruptedException {

        // Enter expense name
        driver.findElement(By.id("expenseName"))
              .sendKeys("Lunch");

        // Enter zero amount
        driver.findElement(By.id("amount"))
              .sendKeys("0");

        Select category = new Select(
            driver.findElement(By.id("category"))
        );
        category.selectByVisibleText("Food");

        driver.findElement(By.id("date")).sendKeys("12-12-2026");

        Select payment = new Select(
            driver.findElement(By.id("payment"))
        );
        payment.selectByVisibleText("UPI");

        // Click Add Expense
        driver.findElement(By.id("submitBtn")).click();

        Thread.sleep(1500);

        // Verify expense was not added
        Assert.assertEquals(
            driver.findElements(By.xpath("//td[text()='Lunch']")).size(),
            0
        );

        System.out.println("Zero Amount Validation Test: Successful!");
    }

    // Close browser after every test
    @AfterMethod
    public void closeBrowser() throws InterruptedException {

        // Wait so we can see the final result
        Thread.sleep(8000);

        driver.quit();
        System.out.println("Browser closed successfully!");
        System.out.println("--------------------------------");
    }
}

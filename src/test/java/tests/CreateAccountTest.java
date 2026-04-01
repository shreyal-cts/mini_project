package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;//validation used
import org.testng.annotations.*;

import base.BaseTest;
import pages.HomePage;
import pages.CreateAccountPage;
import pages.TermsPage;
import utils.DriverFactory;

import java.util.Set;//storing multiple window ids

public class CreateAccountTest extends BaseTest{
    WebDriver driver;

    /*@BeforeClass
    @Parameters("browser")
    public void setup(String browser) {
        driver = DriverFactory.getDriver(browser);   
        driver.manage().window().maximize();
        driver.get("https://www.rediff.com");
    }*/

    @Test
    public void testCreateAccountFlow() {
        //  Click "Create Account"aQA
        HomePage home = new HomePage(driver);
        home.clickCreateAccount();

        // Validate Create Account page
        String actualTitle = driver.getTitle();
        System.out.println("Create Account Page Title: " + actualTitle);
        Assert.assertTrue(actualTitle.toLowerCase().contains("rediffmail"),
                "Expected title to contain 'rediffmail' but was: " + actualTitle);

        //  Count and print all links
        CreateAccountPage accountPage = new CreateAccountPage(driver);
        int linkCount = accountPage.getLinkCount();
        System.out.println("Total links: " + linkCount);

        //  Handle multiple windows
        String parentWindow = driver.getWindowHandle();
        accountPage.clickTermsLink();  // waits + scrolls before clicking

        Set<String> allWindows = driver.getWindowHandles();
        for (String win : allWindows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
                TermsPage terms = new TermsPage(driver);
                String childTitle = terms.getTitle();
                System.out.println("Child Window Title: " + childTitle);

                //  Validate child window title
                Assert.assertTrue(childTitle.toLowerCase().contains("terms"),
                        "Expected child window title to contain 'terms' but was: " + childTitle);

                driver.close(); // close child window
            }
        }

        //  Switch back to parent
        driver.switchTo().window(parentWindow);
        System.out.println("Back to Parent Window Title: " + driver.getTitle());
    }

    @AfterClass
    public void tearDown() {
        driver.quit();  // Close browser
    }
}
package base;


import cleanup.CleanupManager;
import io.restassured.RestAssured;
import org.testng.annotations.*;

public abstract class BaseApiTest {

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeTest() {
        // nothing heavy here
        // test-specific setup stays in test
    }

    @AfterMethod(alwaysRun = true)
    public void afterTest() {
        // optional: test-level cleanup if required
    }

    @AfterMethod(alwaysRun = true)
    public void afterSuite() {
        CleanupManager.cleanupAll();
    }
}

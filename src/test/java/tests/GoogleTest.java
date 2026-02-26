package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import Jenkins.BaseTest;

public class GoogleTest extends BaseTest {

    @Test
    public void verifyGoogleTitle() {
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        Assert.assertEquals(title, "Google");
    }
}
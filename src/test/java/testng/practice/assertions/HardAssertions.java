
package testng.practice.assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions{

    @Test
    public void assertEqualsTest() {
        String expected = "Dashboard";
        String actual = "Dashboard";

        Assert.assertEquals(actual, expected);

        System.out.println("Equals Test Passed");
    }

    @Test
    public void assertNotEqualsTest() {
        String expected = "Google";
        String actual = "Amazon";

        Assert.assertNotEquals(actual, expected);

        System.out.println("Not Equals Test Passed");
    }

    @Test
    public void assertTrueTest() {
        boolean loginStatus = true;

        Assert.assertTrue(loginStatus);

        System.out.println("Login Successful");
    }

    @Test
    public void assertFalseTest() {
        boolean errorMessageDisplayed = false;

        Assert.assertFalse(errorMessageDisplayed);

        System.out.println("Error Message Not Displayed");
    }

    @Test
    public void assertNotNullTest() {
        String username = "Rithika";

        Assert.assertNotNull(username);

        System.out.println("Username is available");
    }

    @Test
    public void assertNullTest() {
        String errorMessage = null;

        Assert.assertNull(errorMessage);

        System.out.println("Error Message is null");
    }
}

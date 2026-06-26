package utils;

import org.testng.Assert;

public class AssertUtil {

    public static void assertTrue(boolean condition, String passMsg, String failMsg) {

        if (condition) {
            System.out.println("PASS: " + passMsg);
            Assert.assertTrue(true);
        } else {
            System.out.println("FAIL: " + failMsg);
            Assert.fail(failMsg);
        }
    }

    public static void assertEquals(String actual, String expected, String message) {

        try {
            Assert.assertEquals(actual, expected);
            System.out.println("PASS: " + message);
        } catch (AssertionError e) {
            System.out.println("FAIL: " + message);
            throw e;
        }
    }

    public static void assertContains(String actual, String expected, String message) {

        if (actual.contains(expected)) {
            System.out.println("PASS: " + message);
        } else {
            System.out.println("FAIL: " + message);
            Assert.fail(message);
        }
    }
}
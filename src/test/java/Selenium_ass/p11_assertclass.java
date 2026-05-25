package Selenium_ass;

import org.junit.Test;

import junit.framework.Assert;

public class p11_assertclass {
			
		@Test
	    public void testAssertEquals() {
	        int expected = 5;
	        int actual = 2 + 3;
	        Assert.assertEquals("Values should be equal", expected, actual);
	    }

	    @Test
	    public void testAssertNotEquals() {
	        int unexpected = 10;
	        int actual = 2 + 3;
	    //    Assert.assertNotEquals("Values should not be equal", unexpected, actual);
	    }

	    @Test
	    public void testAssertTrue() {
	        boolean condition = (5 > 2);
	        Assert.assertTrue("Condition should be true", condition);
	    }

	    @Test
	    public void testAssertFalse() {
	        boolean condition = (2 > 5);
	        Assert.assertFalse("Condition should be false", condition);
	    }
	    @Test
	    public void testFail() {
	        try {
	            int result = 10 / 0; // will throw ArithmeticException
	            Assert.fail("Should have thrown ArithmeticException");
	        } catch (ArithmeticException e) {
	            // Test passes because exception is expected
	        }

	    }
	}


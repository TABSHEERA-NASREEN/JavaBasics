//import junit.framework.TestCase;
//import org.junit.Test;
//
//import static org.junit.Assert.*;
//
//public class MessageUtilTest extends TestCase {
//
//    String message = "Hello World";
//    String message2 = "hello";
//    MessageUtil messageUtil = new MessageUtil(message);
//
//    @Test
//    public void testPrintMessage() {
//        assertEquals(message,messageUtil.printMessage());
//    }
//
//    @Test
//    public void testPrintMessageWrong() {
//        assertNotEquals(message2, messageUtil.printMessage()); //expected, actual
//    }
//
//    @Test
//    public void testAdd() {
//        //test data
//        int num = 5;
//        String temp = null;
//        String str = "Junit is working fine";
//
//        //check for equality
//        assertEquals("Junit is working fine", str);
//
//        //check for false condition
//        assertFalse(num > 6);
//
//        //check for not null value
//        assertNotNull(num);
//
//        //check for null value
//        assertNull(temp);
//    }
//
//
//    @Test
//    public void testAdd2() {
//        //count the number of test cases
//        System.out.println("No of Test Case = "+ this.countTestCases());
//
//        //test getName
//        String name = this.getName();
//        System.out.println("Test Case Name = "+ name);
//
//        //test setName
//        this.setName("testNewAdd");
//        String newName = this.getName();
//        System.out.println("Updated Test Case Name = "+ newName);
//    }
//
//    //tearDown used to close the connection or clean up activities
//    public void tearDown(  ) {
//    }
//
//    @Test(timeout = 1000)
//    public void testPrintMessage2() {
//        System.out.println("Inside testPrintMessage()");
//        messageUtil.printMessage();
//    }
//
//    @Test(expected = ArithmeticException.class)
//    public void testPrintMessage3() {
//        System.out.println("Inside testPrintMessage()");
//        messageUtil.printMessage2();
//    }
//
//}

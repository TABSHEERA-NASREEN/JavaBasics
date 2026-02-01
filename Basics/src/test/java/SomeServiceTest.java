//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class SomeServiceTest {
//
//    @Test
//    public void testSomething() {
//        // Create a mock object for the dependency
//        SomeDependency dependency = Mockito.mock(SomeDependency.class);
//
//        // Stub the behavior of the mock object
//        Mockito.when(dependency.doSomething()).thenReturn("mocked result");
//
//        // Create the service under test and inject the mock dependency
//        SomeService service = new SomeService(dependency);
//
//        // Test the service
//        String result = service.doSomethingElse();
//        assertEquals("mocked result", result);
//
//        // Verify that the dependency was called
//        Mockito.verify(dependency).doSomething();
//    }
//}
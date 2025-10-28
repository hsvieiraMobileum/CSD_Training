import static org.junit.Assert.assertEquals;

import org.junit.Test;

import logic.FizzBuzz;





public class Test_String {

    @Test
    public void test() {

        String result = FizzBuzz.fizzBuzz(4);
        assertEquals("4", result);
    }

}

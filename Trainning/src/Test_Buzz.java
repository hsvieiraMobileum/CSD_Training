import static org.junit.Assert.assertEquals;

import org.junit.Test;

import logic.FizzBuzz;





public class Test_Buzz {

    @Test
    public void test() {

        String result = FizzBuzz.fizzBuzz(25);

        assertEquals("Buzz", result);
    }

}

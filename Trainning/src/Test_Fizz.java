import static org.junit.Assert.assertEquals;

import org.junit.Test;

import logic.FizzBuzz;





public class Test_Fizz {

    @Test
    public void test() {

        String result = FizzBuzz.fizzBuzz(9);
        assertEquals("Fizz", result);
    }

}

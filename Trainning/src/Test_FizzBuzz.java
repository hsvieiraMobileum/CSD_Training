import static org.junit.Assert.assertEquals;

import org.junit.Test;

import logic.FizzBuzz;





public class Test_FizzBuzz {

    @Test
    public void test() {

        String result = FizzBuzz.fizzBuzz(15);

        assertEquals("FizzBuzz", result);
    }

}

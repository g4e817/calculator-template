package at.campus02.swe.logic;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import at.campus02.swe.Calculator;
import at.campus02.swe.CalculatorException;
import at.campus02.swe.Calculator.Operation;

public class CalculatorTest {

    @Test
    public void testSimpleAddOperation() throws Exception {

        //setup
        Calculator calc = new CalculatorImpl();

        //execute
        calc.push(2.0);
        calc.push(3);
        double result = calc.perform(Operation.add);

        //verify
        assertEquals(5, result, 0);


    }

    @Test
    public void testSimpleMulOperation() throws Exception {

        Calculator calc = new CalculatorImpl();
        calc.push(2.0);
        calc.push(3);
        double result = calc.perform(Operation.mul);

        assertEquals(6, result, 0);

    }

    @Test
    public void testSimpleDivOperation() throws Exception {

        Calculator calc = new CalculatorImpl();
        calc.push(6.0);
        calc.push(2);
        double result = calc.perform(Operation.div);

        assertEquals(3, result, 0);

    }





    //
    @Test(expected = CalculatorException.class)
    public void testPopOnEmptyStack() throws Exception {

        Calculator calc = new CalculatorImpl();
        calc.pop();

    }

    @Test
    public void testDivisionByZero() throws Exception {

        //Setup
        Calculator calc = new CalculatorImpl();
        try {
            calc.push(2);
            calc.push(0);
            calc.perform(Operation.div);

            fail("Exception expected");


        } catch (CalculatorException e) {
            assertEquals("Division by zero", e.getMessage());
            // e.getCause()
        }



    }

    @Test
    public void testModuloOperation() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.push(7);
        calc.push(3);

        double result = calc.perform(Operation.mod);

        assertEquals(1, result, 0);
    }

    @Test
    public void testModuloWithoutRemainder() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.push(8);
        calc.push(4);

        double result = calc.perform(Operation.mod);

        assertEquals(0, result, 0);
    }

    @Test
    public void testModuloWithNegativeNumber() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.push(-7);
        calc.push(3);

        double result = calc.perform(Operation.mod);

        assertEquals(-1, result, 0);
    }

    @Test(expected = CalculatorException.class)
    public void testModuloByZero() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.push(7);
        calc.push(0);

        calc.perform(Operation.mod);
    }

    @Test(expected = CalculatorException.class)
    public void testModuloWithOneNumber() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.push(7);

        calc.perform(Operation.mod);
    }
    @Test
    public void testSinZero() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.push(0);

        double result = calc.perform(Operation.sin);

        assertEquals(0.0, result, 1e-9);
    }

    @Test
    public void testCosZero() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.push(0);

        double result = calc.perform(Operation.cos);

        assertEquals(1.0, result, 1e-9);
    }

    @Test
    public void testSinPiHalf() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.push(Math.PI / 2);

        double result = calc.perform(Operation.sin);

        assertEquals(1.0, result, 1e-9);
    }

    @Test
    public void testCosPi() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.push(Math.PI);

        double result = calc.perform(Operation.cos);

        assertEquals(-1.0, result, 1e-9);
    }

    @Test(expected = CalculatorException.class)
    public void testSinWithEmptyStack() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.perform(Operation.sin);
    }

    @Test(expected = CalculatorException.class)
    public void testCosWithEmptyStack() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.perform(Operation.cos);
    }

    @Test(expected = CalculatorException.class)
    public void testDotProductRejectsFractionalLength() throws Exception {
        Calculator calc = new CalculatorImpl();
        calc.push(2);
        calc.push(3);
        calc.push(1.5);

        calc.perform(Operation.dotproduct);
    }

    @Test(expected = CalculatorException.class)
    public void testDotProductRejectsMissingVectorValues() throws Exception {
        Calculator calc = new CalculatorImpl();
        calc.push(1);
        calc.push(3);
        calc.push(2);
        calc.push(2);

        calc.perform(Operation.dotproduct);
    }

    @Test(expected = CalculatorException.class)
    public void testDotProductRejectsEmptyStack() throws Exception {
        Calculator calc = new CalculatorImpl();

        calc.perform(Operation.dotproduct);
    }

}
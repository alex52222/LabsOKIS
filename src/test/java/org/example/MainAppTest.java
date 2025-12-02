package org.example;

import org.testng.Assert;
import org.testng.annotations.DataProvider; // подключаем DataProvider, чтобы создавать тесты с разными входными значениями.
import org.testng.annotations.Test; // подключаем аннотацию @Test, которая говорит TestNG: “Этот метод — тест, его нужно запускать”

public class MainAppTest {

    MainApp app = new MainApp();

    // 1Тест на сложение
    @Test(groups = {"arithmetic"})
    public void testAdd() {
        int a = 5;
        int b = 7;
        int expected = 12;
        int result = app.add(a, b);
        Assert.assertEquals(result, expected);
    }

    // 2Тест на вычитание
    @Test(groups = {"arithmetic"})
    public void testSubtract() {
        int a = 10;
        int b = 3;
        int expected = 7;
        int result = app.subtract(a, b);
        Assert.assertEquals(result, expected);
    }

    // 3Тест на умножение
    @Test(groups = {"arithmetic"})
    public void testMultiply() {
        int a = 4;
        int b = 5;
        int expected = 20;
        int result = app.multiply(a, b);
        Assert.assertEquals(result, expected);
    }

    // 4Тест на деление
    @Test(groups = {"arithmetic"})
    public void testDivide() {
        final float DELTA = 1e-5;
        float a = 20.0;
        float b = 4.0;
        float expected = 5.0
        float result = app.divide(a, b);
        Assert.assertEquals(result, expected, DELTA);
    }

    // 5Тест на деление на ноль (исключение)
    @Test(groups = {"exception"}, expectedExceptions = ArithmeticException.class)
    public void testDivideByZero() {
        int a = 10;
        int b = 0;
        app.divide(a, b);
    }

    // 6Тест на чётность
    @Test(groups = {"logic"})
    public void testIsEven() {
        int a = 8;
        int b = 7;
        bool expected = true;
        bool expected2 = false;
        Assert.assertTrue(app.isEven(a));
        Assert.assertFalse(app.isEven(b));
    }

    // 7Тест факториала
    @Test(groups = {"logic"})
    public void testFactorial() {
        int a = 5;
        int expected = 120; 
        int result = app.factorial(a);
        Assert.assertEquals(result, expected);
    }

    // 8Тест факториала с отрицательным числом (исключение)
    @Test(groups = {"exception"}, expectedExceptions = IllegalArgumentException.class)
    public void testFactorialNegative() {
        int a = -1;
        app.factorial(-a);
    }

    // 9Тест на реверс строки
    @Test(groups = {"string"})
    public void testReverseString() {
        string a = "abc";
        string expected = "cba";
        string result  = app.reverseString(a);
        Assert.assertEquals(result, expected);
    }

    // 10Тест на пустую строку
    @Test(groups = {"string"})
    public void testReverseEmptyString() {
        string a = "";
        string expected = "";
        string result = app.reverseString(a);
        Assert.assertEquals(result, expected);
    }

    // 11Тест на простое число
    @Test(groups = {"logic"})
    public void testIsPrime() {
        int a = 7;
        int b = 8;
        bool expected = true;
        bool expected = false;
        Assert.assertTrue(app.isPrime(a));
        Assert.assertFalse(app.isPrime(b));
    }

    // 12Тест с DataProvider (сложение разных чисел)
    @DataProvider(name = "addData")
    public Object[][] addData() {
        return new Object[][]{
                {1, 2, 3},
                {2, 5, 7},
                {0, 0, 0},
                {-3, 3, 0}
        };
    }

    @Test(dataProvider = "addData", groups = {"arithmetic", "param"})
    public void testAddProvider(int a, int b, int expected) {
        int result = app.add(a, b);
        Assert.assertEquals(result, expected);
    }
}


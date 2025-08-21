public class Calculator {
    public int add(int a, int b) { return a + b; }
    public int subtract(int a, int b) { 
        int c =  0 - b;
        return a + c;
     }
    public int multiply(int a, int b) { return a * b; }
    public double divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Divide by zero");
        return (double)a / b;
    }
}
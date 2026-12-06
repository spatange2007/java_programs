class Calculator {
    int add(int a, int b) {
        return a + b;
    }
}
public class Main {
    public static void main(String[] args){
        Calculator calc = new Calculator();
        System.out.println("sum:" + calc.add(5, 10));
    }
}
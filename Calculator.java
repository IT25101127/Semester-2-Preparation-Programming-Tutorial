public class Calculator {

    // Method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method to multiply two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method to square an integer
    public int square(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // First expression: (3 * 4 + 5 * 7)^2
        int part1 = calc.multiply(3, 4);  // 3*4 = 12
        int part2 = calc.multiply(5, 7);  // 5*7 = 35
        int sum1 = calc.add(part1, part2); // 12 + 35 = 47
        int result1 = calc.square(sum1);   // 47^2 = 2209

        System.out.println("(3 * 4 + 5 * 7)^2 = " + result1);

        // Second expression: (4 + 7)^2 + (8 + 3)^2
        int sum2 = calc.add(4, 7);         // 4 + 7 = 11
        int sum3 = calc.add(8, 3);         // 8 + 3 = 11
        int square1 = calc.square(sum2);   // 11^2 = 121
        int square2 = calc.square(sum3);   // 11^2 = 121
        int result2 = calc.add(square1, square2); // 121 + 121 = 242

        System.out.println("(4 + 7)^2 + (8 + 3)^2 = " + result2);
    }
}

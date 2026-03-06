import java.util.Scanner;

class SwitchCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double first = input.nextDouble();
        double second = input.nextDouble();
        String operator = input.next();

        double result;

        switch (operator) {
            case "+":
                result = first + second;
                System.out.println(result);
                break;
            case "-":
                result = first - second;
                System.out.println(result);
                break;
            case "*":
                result = first * second;
                System.out.println(result);
                break;
            case "/":
                result = first / second;
                System.out.println(result);
                break;
            default:
                System.out.println("Invalid Operator");
        }

        input.close();
    }
}
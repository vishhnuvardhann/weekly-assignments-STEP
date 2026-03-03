import java.util.Scanner;

class QuotientRemainderCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number1;
        int number2;

        System.out.print("Enter First Number: ");
        number1 = input.nextInt();

        System.out.print("Enter Second Number: ");
        number2 = input.nextInt();

        int quotient = number1 / number2;
        int remainder = number1 % number2;

        System.out.println("The Quotient is " + quotient +
                " and Remainder is " + remainder +
                " of two number " + number1 + " and " + number2);

        input.close();
    }
}
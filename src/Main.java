import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        String menu = """
                [0] - exit
                [1] - set values
                [2] - addition
                [3] - subtraction
                [4] - multiplication
                [5] - division
                [6] - show result
                """;
        Fraction fraction1 = new Fraction(1, 1);
        Fraction fraction2 = new Fraction(1, 1);
        Fraction result = new Fraction(1, 1);
        int numerator1;
        int numerator2;
        int denominator1;
        int denominator2;
        int answer;
        do {
            System.out.println(menu);
            answer = intInput("Choose option: ");

            switch (answer) {
                case 1:
                    numerator1 = intInput("Enter numerator 1: ");
                    numerator2 = intInput("Enter numerator 2: ");
                    denominator1 = intInput("Enter denominator 1: ");
                    denominator2 = intInput("Enter denominator 2: ");
                    fraction1.setNumerator(numerator1);
                    fraction1.setDenominator(denominator1);
                    fraction2.setNumerator(numerator2);
                    fraction2.setDenominator(denominator2);
                    break;
                case 2:
                    result = fraction1.addition(fraction2);
                    sleep(3000);
                    break;
                case 3:
                    result = fraction1.subtraction(fraction2);
                    sleep(3000);
                    break;
                case 4:
                    result = fraction1.multiplication(fraction2);
                    sleep(3000);
                    break;
                case 5:
                    result = fraction1.division(fraction2);
                    sleep(3000);
                    break;
                case 6:
                    System.out.print("Result of last action is ");
                    result.show();
                    sleep(3000);
                    break;
            }
        } while(answer != 0);
    }

    public static void sleep(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private static int intInput(String text) {
        Scanner scn = new Scanner(System.in);
        int num;
        while (true) {
            try {
                System.out.print(text);
                num = scn.nextInt();
                return num;
            } catch (InputMismatchException e) {
                System.out.println("You can only enter integer");
                scn.next();
            }
        }
    }
}
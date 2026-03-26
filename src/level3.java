import java.util.Scanner;

public class level3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Program (1-11):");
        System.out.println("1. Leap Year (if-else)");
        System.out.println("2. Leap Year (single condition)");
        System.out.println("3. Marks, Percentage & Grade");
        System.out.println("4. Prime Number");
        System.out.println("5. Armstrong Number");
        System.out.println("6. Count Digits");
        System.out.println("7. BMI Calculator");
        System.out.println("8. Harshad Number");
        System.out.println("9. Abundant Number");
        System.out.println("10. Calculator (switch)");
        System.out.println("11. Day of Week");

        int choice = sc.nextInt();

        switch (choice) {

            // 1. Leap Year (if-else)
            case 1:
                System.out.print("Enter year: ");
                int year = sc.nextInt();

                if (year >= 1582) {
                    if (year % 4 == 0) {
                        if (year % 100 == 0) {
                            if (year % 400 == 0)
                                System.out.println("Leap Year");
                            else
                                System.out.println("Not a Leap Year");
                        } else
                            System.out.println("Leap Year");
                    } else
                        System.out.println("Not a Leap Year");
                } else {
                    System.out.println("Invalid year (before 1582)");
                }
                break;

            // 2. Leap Year (single condition)
            case 2:
                System.out.print("Enter year: ");
                int y = sc.nextInt();

                if (y >= 1582 && ((y % 4 == 0 && y % 100 != 0) || (y % 400 == 0)))
                    System.out.println("Leap Year");
                else
                    System.out.println("Not a Leap Year");
                break;

            // 3. Marks & Grade
            case 3:
                System.out.print("Enter Physics, Chemistry, Maths marks: ");
                double p = sc.nextDouble();
                double c = sc.nextDouble();
                double m = sc.nextDouble();

                double percentage = (p + c + m) / 3;

                System.out.println("Percentage = " + percentage);

                if (percentage >= 90)
                    System.out.println("Grade A");
                else if (percentage >= 75)
                    System.out.println("Grade B");
                else if (percentage >= 50)
                    System.out.println("Grade C");
                else
                    System.out.println("Fail");
                break;

            // 4. Prime Number
            case 4:
                System.out.print("Enter number: ");
                int num = sc.nextInt();

                boolean isPrime = true;

                if (num <= 1) isPrime = false;

                for (int i = 2; i < num; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }

                if (isPrime)
                    System.out.println("Prime Number");
                else
                    System.out.println("Not Prime");
                break;

            // 5. Armstrong Number
            case 5:
                System.out.print("Enter number: ");
                int number = sc.nextInt();

                int original = number;
                int sum = 0;

                while (number != 0) {
                    int digit = number % 10;
                    sum += digit * digit * digit;
                    number /= 10;
                }

                if (sum == original)
                    System.out.println("Armstrong Number");
                else
                    System.out.println("Not Armstrong");
                break;

            // 6. Count Digits
            case 6:
                System.out.print("Enter number: ");
                int n = sc.nextInt();

                int count = 0;

                while (n != 0) {
                    n /= 10;
                    count++;
                }

                System.out.println("Number of digits = " + count);
                break;

            // 7. BMI
            case 7:
                System.out.print("Enter weight (kg): ");
                double weight = sc.nextDouble();

                System.out.print("Enter height (cm): ");
                double height = sc.nextDouble();

                double heightMeter = height / 100;
                double bmi = weight / (heightMeter * heightMeter);

                System.out.println("BMI = " + bmi);

                if (bmi < 18.5)
                    System.out.println("Underweight");
                else if (bmi < 25)
                    System.out.println("Normal");
                else if (bmi < 30)
                    System.out.println("Overweight");
                else
                    System.out.println("Obese");
                break;

            // 8. Harshad Number
            case 8:
                System.out.print("Enter number: ");
                int hnum = sc.nextInt();

                int temp = hnum;
                int sumDigits = 0;

                while (temp != 0) {
                    sumDigits += temp % 10;
                    temp /= 10;
                }

                if (hnum % sumDigits == 0)
                    System.out.println("Harshad Number");
                else
                    System.out.println("Not Harshad Number");
                break;

            // 9. Abundant Number
            case 9:
                System.out.print("Enter number: ");
                int anum = sc.nextInt();

                int sumDiv = 0;

                for (int i = 1; i < anum; i++) {
                    if (anum % i == 0)
                        sumDiv += i;
                }

                if (sumDiv > anum)
                    System.out.println("Abundant Number");
                else
                    System.out.println("Not Abundant");
                break;

            // 10. Calculator
            case 10:
                System.out.print("Enter first number: ");
                double a = sc.nextDouble();

                System.out.print("Enter second number: ");
                double b = sc.nextDouble();

                System.out.print("Enter operator (+ - * /): ");
                char op = sc.next().charAt(0);

                switch (op) {
                    case '+':
                        System.out.println("Result = " + (a + b));
                        break;
                    case '-':
                        System.out.println("Result = " + (a - b));
                        break;
                    case '*':
                        System.out.println("Result = " + (a * b));
                        break;
                    case '/':
                        System.out.println("Result = " + (a / b));
                        break;
                    default:
                        System.out.println("Invalid Operator");
                }
                break;

            // 11. Day of Week
            case 11:
                System.out.print("Enter month, day, year: ");
                int m1 = sc.nextInt();
                int d = sc.nextInt();
                int y1 = sc.nextInt();

                int y0 = y1 - (14 - m1) / 12;
                int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
                int m0 = m1 + 12 * ((14 - m1) / 12) - 2;
                int day = (d + x + (31 * m0) / 12) % 7;

                System.out.println("Day of week (0=Sunday...6=Saturday): " + day);
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
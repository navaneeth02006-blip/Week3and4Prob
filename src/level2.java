import java.util.Scanner;

public class level2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Program (1-14):");
        System.out.println("1. Odd/Even Numbers");
        System.out.println("2. Employee Bonus");
        System.out.println("3. Multiplication Table (6 to 9)");
        System.out.println("4. FizzBuzz (for loop)");
        System.out.println("5. FizzBuzz (while loop)");
        System.out.println("6. Youngest & Tallest Friend");
        System.out.println("7. Factors (for loop)");
        System.out.println("8. Factors (while loop)");
        System.out.println("9. Greatest Factor (for loop)");
        System.out.println("10. Greatest Factor (while loop)");
        System.out.println("11. Multiples below 100");
        System.out.println("12. Power (for loop)");
        System.out.println("13. Multiples (while loop)");
        System.out.println("14. Power (while loop)");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter number: ");
                int n = sc.nextInt();

                for (int i = 1; i <= n; i++) {
                    if (i % 2 == 0)
                        System.out.println(i + " is Even");
                    else
                        System.out.println(i + " is Odd");
                }
                break;

            case 2:
                System.out.print("Enter salary: ");
                double salary = sc.nextDouble();

                System.out.print("Enter years of service: ");
                int years = sc.nextInt();

                if (years > 5) {
                    double bonus = salary * 0.05;
                    System.out.println("Bonus = " + bonus);
                } else {
                    System.out.println("No Bonus");
                }
                break;

            case 3:
                System.out.print("Enter number: ");
                int num = sc.nextInt();

                for (int i = 6; i <= 9; i++) {
                    System.out.println(num + " * " + i + " = " + (num * i));
                }
                break;

            case 4:
                System.out.print("Enter number: ");
                int f = sc.nextInt();

                for (int i = 1; i <= f; i++) {
                    if (i % 3 == 0 && i % 5 == 0)
                        System.out.println("FizzBuzz");
                    else if (i % 3 == 0)
                        System.out.println("Fizz");
                    else if (i % 5 == 0)
                        System.out.println("Buzz");
                    else
                        System.out.println(i);
                }
                break;

            case 5:
                System.out.print("Enter number: ");
                int w = sc.nextInt();

                int i = 1;
                while (i <= w) {
                    if (i % 3 == 0 && i % 5 == 0)
                        System.out.println("FizzBuzz");
                    else if (i % 3 == 0)
                        System.out.println("Fizz");
                    else if (i % 5 == 0)
                        System.out.println("Buzz");
                    else
                        System.out.println(i);
                    i++;
                }
                break;

            case 6:
                System.out.print("Enter ages of Amar, Akbar, Anthony: ");
                int a1 = sc.nextInt(), a2 = sc.nextInt(), a3 = sc.nextInt();

                System.out.print("Enter heights of Amar, Akbar, Anthony: ");
                int h1 = sc.nextInt(), h2 = sc.nextInt(), h3 = sc.nextInt();

                int youngest = Math.min(a1, Math.min(a2, a3));
                int tallest = Math.max(h1, Math.max(h2, h3));

                System.out.println("Youngest age = " + youngest);
                System.out.println("Tallest height = " + tallest);
                break;

            case 7:
                System.out.print("Enter number: ");
                int fact = sc.nextInt();

                for (int j = 1; j < fact; j++) {
                    if (fact % j == 0)
                        System.out.println(j);
                }
                break;

            case 8:
                System.out.print("Enter number: ");
                int fact2 = sc.nextInt();

                int k = 1;
                while (k < fact2) {
                    if (fact2 % k == 0)
                        System.out.println(k);
                    k++;
                }
                break;

            case 9:
                System.out.print("Enter number: ");
                int num9 = sc.nextInt();

                int greatest = 1;

                for (int j = num9 - 1; j >= 1; j--) {
                    if (num9 % j == 0) {
                        greatest = j;
                        break;
                    }
                }

                System.out.println("Greatest factor = " + greatest);
                break;

            case 10:
                System.out.print("Enter number: ");
                int num10 = sc.nextInt();

                int gf = 1;
                int counter = num10 - 1;

                while (counter >= 1) {
                    if (num10 % counter == 0) {
                        gf = counter;
                        break;
                    }
                    counter--;
                }

                System.out.println("Greatest factor = " + gf);
                break;

            case 11:
                System.out.print("Enter number (<100): ");
                int m = sc.nextInt();

                for (int j = 100; j >= 1; j--) {
                    if (j % m == 0)
                        System.out.println(j);
                }
                break;

            case 12:
                System.out.print("Enter number: ");
                int base = sc.nextInt();

                System.out.print("Enter power: ");
                int power = sc.nextInt();

                int result = 1;

                for (int j = 1; j <= power; j++) {
                    result *= base;
                }

                System.out.println("Result = " + result);
                break;

            case 13:
                System.out.print("Enter number: ");
                int num13 = sc.nextInt();

                int c = 100;
                while (c >= 1) {
                    if (c % num13 == 0)
                        System.out.println(c);
                    c--;
                }
                break;

            case 14:
                System.out.print("Enter number: ");
                int b = sc.nextInt();

                System.out.print("Enter power: ");
                int p = sc.nextInt();

                int res = 1;
                int count = 0;

                while (count < p) {
                    res *= b;
                    count++;
                }

                System.out.println("Result = " + res);
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
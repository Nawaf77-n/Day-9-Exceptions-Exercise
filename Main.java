import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        /*
        1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
two numbers , takes two numbers as input
Test Data:
Input first number: 125
Input second number: 24
Expected Output :
125 + 24 = 149
125 - 24 = 101
125 x 24 = 3000
125 / 24 = 5
125 mod 24 = 5
         */

        try {
            System.out.println("Enter two numbers: ");
            int number1_opeartions = input.nextInt();
            int nubmer2_opeartions = input.nextInt();

            int sum_opeartions = number1_opeartions + nubmer2_opeartions;
            int sub_opeartions = number1_opeartions - nubmer2_opeartions;
            int mult_opeartions = number1_opeartions * nubmer2_opeartions;
            int divide_opeartions = number1_opeartions / nubmer2_opeartions;
            int reminder_opeartions = number1_opeartions % nubmer2_opeartions;

            System.out.println(number1_opeartions + " + " + nubmer2_opeartions + " = " + sum_opeartions);
            System.out.println(number1_opeartions + " - " + nubmer2_opeartions + " = " + sub_opeartions);
            System.out.println(number1_opeartions + " x " + nubmer2_opeartions + " = " + mult_opeartions);
            System.out.println(number1_opeartions + " / " + nubmer2_opeartions + " = " + divide_opeartions);
            System.out.println(number1_opeartions + " mod " + nubmer2_opeartions + " = " + reminder_opeartions);
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (ArithmeticException e) {
            System.out.println("You can't divide a number by zero");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        2. Write a Java program that takes a number as input and prints its multiplication table up to
10.
Test Data:
Input a number: 8 Expected
Output :
8 x 1 = 8
8 x 2 = 16
8 x 3 = 24
...
8 x 10 = 80
         */

        try {
            System.out.println("Enter a number to print its multiplication table up to 10: ");
            int num_to_mult = input.nextInt();
            for (int i = 1; i <= 10; i++) {
                System.out.println(num_to_mult + " x " + i + " = " + num_to_mult * i);
            }
        }
        catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
       3. Write a Java program to print the area and perimeter of a circle.
2
Test Data:
Radius = 7.5
Expected Output
Perimeter is = 47.12388980384689
Area is = 176.71458676442586
         */


        try {

            System.out.println("Enter the radius of the circle to calculate its area and perimeter: ");
            double circle_radius = input.nextDouble();

            double pi = 3.14;
            double circle_area = (pi * (circle_radius * circle_radius));
            double circle_perimeter = (2 * pi * circle_radius);

            System.out.println("Perimeter is = " + circle_perimeter + "\n" + "Area is = " + circle_area);
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a radius for the circle");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

        input.nextLine();

        /*
        4. Java program to find out the average of a set of integers
Enter the count of numbers:
5
Enter an integer:
3
Enter an integer:
8
Enter an integer:
6
Enter an integer:
7
Enter an integer:
2
The average is: 5.2
         */

        try {
            System.out.println("Enter the count of number: \n");
            double numbers_of_count = input.nextDouble();
            double sum = 0;

            for (int i = 1; i <= numbers_of_count; i++) {
                System.out.println("Enter an integer: ");
                double input_integer = input.nextDouble();
                sum += input_integer;
            }

            double average_number = (sum / numbers_of_count);
            System.out.println("The average = " + average_number);
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }



        /*
        5. Write a Java program that accepts three integers as input, adds the first two integers
together, and then determines whether the sum is equal to the third integer.
3
Sample Output:
Input the first number : 5
Input the second number: 10
Input the third number : 15
The result is: true
--------
Input the first number : 10
Input the second number: 20
Input the third number : 25
The result is: false
         */


        try {
            System.out.println("Enter three numbers: ");
            int number1 = input.nextInt();
            int number2 = input.nextInt();
            int number3 = input.nextInt();

            int sum_two_numbers = number1 + number2;

            System.out.println("Input of the first number : " + number1);
            System.out.println("Input of the second number : " + number2);
            System.out.println("Input of the third number : " + number3);

            if (sum_two_numbers == number3) {
                System.out.println("The result is: true");
            } else {
                System.out.println("The result is: false");
            }
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        6. Write a Java program to reverse a word.
Sample Output:
Input a word: dsaf
Reverse word: fasd
         */


        try {
            System.out.println("Enter a word: ");
            String pre_rev1 = input.nextLine(); //dummy
            String pre_rev = input.nextLine();
            int length = pre_rev.length() - 1;

            for (int i = 0; i <= length; length--) {
                System.out.print(pre_rev.charAt(length));
            }
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        7 - Java program to check whether the given number is even or odd
Enter a number:
33
The number is Odd
Enter a number:
24
The number is Even
         */

        try {
            System.out.println("\nEnter a number to check if it's even or odd");
            int number_even_odd = input.nextInt();

            if (number_even_odd % 2 == 0) {
                System.out.println("The number is even");
            } else {
                System.out.println("The number is odd");
            }
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        8 - Java program to convert the temperature in Centigrade to Fahrenheit
4
Enter temperature in Centigrade:
43
Temperature in Fahrenheit is: 109.4
         */

        try {
            System.out.println("Enter a temperature in Centigrade: ");
            double temp_in_c = input.nextDouble();
            double temp_to_fah = (temp_in_c * 1.8) + 32;

            System.out.println("Temperature in Fahrenheit is: " + temp_to_fah);
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        9.Write a Java program that takes a string and a number from the user,then prints the
character in the given index.
Test Data:
Input a string: Java Bootcamp
Input a number: 1
Expected Output:
a
         */


        try {
            System.out.println("Input a string: ");
            String string_input1 = input.nextLine();
            String string_input = input.nextLine();
            System.out.println("Input a number: ");
            int num_char = input.nextInt();

            System.out.println("The character is: " + string_input.charAt(num_char));
        }
        catch (StringIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        10. Write a Java program to print the area and perimeter of a rectangle.
Test Data:
Width = 5.6 Height = 8.5
Expected Output
Area is 5.6 * 8.5 = 47.60
Perimeter is 2 * (5.6 + 8.5) = 28.20
         */

        try {
            System.out.println("Enter the width of the rectangle: ");
            double rec_width = input.nextDouble();
            System.out.println("Enter the height of the rectangle: ");
            double rec_height = input.nextDouble();

            double rec_area = rec_width * rec_height;
            double rec_perimeter = 2 * (rec_width + rec_height);

            System.out.println("Area is " + rec_width + " * " + rec_height + " = " + rec_area);
            System.out.println("Perimeter is " + "2 * (" + rec_width + " + " + rec_height + ") = " + rec_perimeter);
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        11. Write a Java program to compare two numbers.
Input Data:
Input first integer: 25
Input second integer: 39
Expected Output
25 != 39
25 < 39
25 <= 39
         */

        try {

            System.out.println("Input first integer: ");
            int num1_comp = input.nextInt();
            System.out.println("Input second integer: ");
            int num2_comp = input.nextInt();


            com(num1_comp, num2_comp);
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }




        /*
        12. Write a Java program to convert seconds to hours, minutes and seconds.
Sample Output:
Input seconds: 86399
23:59:59
         */

        try {
            System.out.println("Enter seconds to convert them to hours, minutes and seconds. ");
            int total_seconds = input.nextInt();

            int hours = total_seconds / 60;
            int minutes = hours % 60;
            int seconds = total_seconds % 60;
            hours /= 60;

            System.out.println(hours + ":" + minutes + ":" + seconds);
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        13. Write a Java program that accepts four integers from the user and prints equal if all
four are equal, and not equal otherwise.
Sample Output:
Input first number: 25
Input second number: 37
Input third number: 45
Input fourth number: 23
Numbers are not equal!
         */

        try {
            System.out.println("Enter four integers: ");
            int user_input1 = input.nextInt();
            int user_input2 = input.nextInt();
            int user_input3 = input.nextInt();
            int user_input4 = input.nextInt();

            equal(user_input1, user_input2, user_input3, user_input4);

        } catch  (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        14. Write a Java program that reads an integer and check whether it is negative, zero, or
positive.
Test Data Input a number: 7 Expected Output :
Number is positive
         */

       try {
           System.out.println("Enter a number: ");
           int test_check_pos_neg = input.nextInt();

           check_value(test_check_pos_neg);
       }
       catch (InputMismatchException e) {
           System.out.println("Enter a number");
       }
       catch (Exception e) {
           System.out.println(e.getMessage());
       }


        /*
        15.Write a program to enter the numbers till the user wants and at the end it
should display the count of positive, negative and zeros entered (End loop use -1 ,
Don’t count -1).
Test data
1
3
0
-2
-4
-1
2 positives
1 zero
2 negatives
         */


        try {
            int sum_positive = 0;
            int sum_negative = 0;
            int zeros = 0;

            while (true) {
                System.out.println("Enter a number: ");
                int numbers_p_n_0 = input.nextInt();

                if (numbers_p_n_0 == -1) {
                    break;
                } else if (numbers_p_n_0 > 0) {
                    sum_positive++;
                } else if (numbers_p_n_0 == 0) {
                    zeros++;
                } else {
                    sum_negative++;
                }
            }

            System.out.println(sum_positive + " positives");
            System.out.println(zeros + " zero");
            System.out.println(sum_negative + " negatives");
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        16 - Write a program that prompts the user to input an integer and then outputs the
number with the digits reversed.
For example, if the input is 12345, the output should be 54321
         */

        try {
            System.out.println("Enter a number: ");
            int num_before_reverse = input.nextInt();

            int after_reverse = 0;

            while (num_before_reverse != 0) {
                after_reverse = after_reverse * 10 + num_before_reverse % 10;
                num_before_reverse /= 10;
            }

            System.out.println("The reverse number is: " + after_reverse);
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        17 - Write a program to enter the numbers till the user wants and at the end the
program should display the largest and smallest numbers entered.
enter the number : 4
enter the number : 5
enter the number : -1
enter the number : 9
the large number : 9
the small number : -1
         */

        int number_l_s = 0;
        int largest;
        int smallest;
        char choice;
        largest = number_l_s;
        smallest = number_l_s;


        try {
            do {
                System.out.println("Enter a number: ");
                number_l_s = input.nextInt();

                if (number_l_s > largest) {
                    largest = number_l_s;
                }
                if (number_l_s < smallest) {
                    smallest = number_l_s;
                }

                System.out.println("Do you want to continue? Enter 'y' or 'n'");
                choice = input.next().charAt(0);
            } while (choice == 'y' || choice == 'Y');


            System.out.println("The large number = " + largest);
            System.out.println("The smallest number = " + smallest);
            input.nextLine();
        }
        catch (InputMismatchException e) {
            System.out.println("Enter a number");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }


        /*
        18 - Determine and print the number of times the character ‘a’ appears in the input
entered by the user.
Enter String:
Java bootcamp
Output: Number of a's: 3
         */

        try {

            System.out.println("Enter an input: ");
            String character_a = input.nextLine().toLowerCase();

            int numbers_of_a = 0;

            for (int i = 0; i <= character_a.length() - 1; i++) {
                if (character_a.charAt(i) == 'a') {
                    numbers_of_a += 1;
                }
            }

            System.out.println("Number of a's: " + numbers_of_a);
        }
        catch (StringIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }


    }

    /* ------------------------------------------------------------------------------ */



       /*
        11. Write a Java program to compare two numbers.
Input Data:
Input first integer: 25
Input second integer: 39
Expected Output
25 != 39
25 < 39
25 <= 39
         */

    public static void com (int num1, int num2) throws InputMismatchException {

        try {

            if (num1 == num2) {
                System.out.println(num1 + " = " + num2);
            }
            if (num1 != num2) {
                System.out.println(num1 + " != " + num2);
            }
            if (num1 < num2) {
                System.out.println(num1 + " < " + num2);
            }
            if (num1 <= num2) {
                System.out.println(num1 + " <= " + num2);
            }
            if (num1 > num2) {
                System.out.println(num1 + " > " + num2);
            }
            if (num1 >= num2) {
                System.out.println(num1 + " >= " + num2);
            }
        } catch (InputMismatchException e) {
            System.out.println("Enter a number");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }



    /*
        13. Write a Java program that accepts four integers from the user and prints equal if all
four are equal, and not equal otherwise.
Sample Output:
Input first number: 25
Input second number: 37
Input third number: 45
Input fourth number: 23
Numbers are not equal!
         */

    public static void equal (int num1, int num2, int num3, int num4) throws InputMismatchException {

       try {

        if (num1 == num2 && num2 == num3 && num3 == num4) {
            System.out.println("Numbers are equal");
        }
        else {
            System.out.println("Numbers are not equal");
        }
    }
       catch (InputMismatchException e) {
           System.out.println("Enter a number.");
       }
       catch (Exception e) {
           System.out.println(e.getMessage());
       }
    }


    /*
    14. Write a Java program that reads an integer and check whether it is negative, zero, or
positive.
Test Data Input a number: 7 Expected Output :
Number is positive
         */


    public static void check_value (int num) throws InputMismatchException {

       try {
           if (num > 0) {
               System.out.println("Number is positive");
           } else if (num < 0) {
               System.out.println("Number is negative");
           } else {
               System.out.println("Number is 0");
           }
       }
       catch (InputMismatchException e) {
           System.out.println("Enter a number");
       }
       catch (Exception e) {
           System.out.println(e.getMessage());
       }
    }
}
import java.util.Scanner;
public class day2 {
    public static void main(String[] args){
        int num = 10;
        int num2 = 20;
        int sum = num + num2;
        float average = sum / 2.0f;
        float product = num * num2;
        Double quotient = (double) num / num2;
        Double remainder = (double) num % num2;
        Boolean isGreater = num > num2;
        Boolean isEqual = num == num2;
        System.out.println("The sum of " + num + " and " + num2 + " is: " + sum);
        System.out.println("The average of " + num + " and " + num2 + " is: " + average);
        System.out.println("The product of " + num + " and " + num2 + " is: " + product);
        System.out.println("The quotient of " + num + " and " + num2 + " is: " + quotient);
        System.out.println("The remainder of " + num + " and " + num2 + " is: " + remainder);
        System.out.println(num + " is greater than " + num2 + ": " + isGreater);
        System.out.println(num + " is equal to " + num2 + ": " + isEqual);

    }
}

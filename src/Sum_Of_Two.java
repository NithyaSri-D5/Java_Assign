import java.util.Scanner;

public class Sum_Of_Two {
    public static void main(String[] Args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two values:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("Sum of two numbers:" + sum);
    }

}

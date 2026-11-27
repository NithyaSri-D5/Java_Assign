import java.util.Scanner;

public class Swapping_Third_Var {
    public static void main (String[] Args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value for a :");
        int a = sc.nextInt();
        System.out.println("Enter the value for b :");
        int b = sc.nextInt();
        int c;
        System.out.println("Before Swap:");
        System.out.println("a="+a);
        System.out.println("b="+b);
        c = a;
        a = b;
        b = c;
        System.out.println("After Swap:");
        System.out.println("a="+a);
        System.out.println("b="+b);

    }
}

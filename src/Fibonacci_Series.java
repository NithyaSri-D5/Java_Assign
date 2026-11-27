import java.util.Scanner;

public class Fibonacci_Series {

        public static void main(String[] Args){
            Scanner sc = new Scanner (System.in);
            System.out.println("Enter a value");
            int n = sc.nextInt();
            int a =0;
            int b = 1;
            if(n == 1){
                System.out.println(a);
            return;
            }
            System.out.println(a);
            System.out.println(b);
        for (int i = 3;i<=n;i++){
            int c = a+b;
            System.out.println(c);
            a = b;
            b = c;
            }
        }
    }



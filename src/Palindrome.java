import java.util.Scanner;

public class Palindrome {

        public static void main(String[]args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a value");
            int n = sc.nextInt();
            int rev =0;
            int temp =n;
            while(n>0){
                int r=n%10;
                rev=(rev*10)+r;
                n=n/10;
            }
            System.out.println(rev);
            if (temp == rev)
            System.out.println(rev+" is a palindrome");
            else
                System.out.println(rev+" is not a palindrome");
        }
    }



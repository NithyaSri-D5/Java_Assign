import java.util.Scanner;

public class Armstrong {


        public static void main(String[]args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a value");
            int n = sc.nextInt();
            int count =0;
            int sum=0;
            int temp =n;
            while(n>0){
                n /= 10;
                count++;
            }
            n =temp;
            while(n>0){
                int r=n%10;
                sum=sum + (int)Math.pow(r,count);
                n=n/10;
            }
            System.out.println(sum);
            if (temp == sum)
                System.out.println("Armstrong number");
            else
                System.out.println("Not An Armstrong number");
        }
    }





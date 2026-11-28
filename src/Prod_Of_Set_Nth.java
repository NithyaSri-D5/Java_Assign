import java.util.Scanner;

public class Prod_Of_Set_Nth {

        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a value");
            int n = sc.nextInt();
            int prod = 1;
            while(n>0){
                int r = n%10;
                prod*=r;
                n=n/10;
            }
            System.out.println(prod);
        }
    }




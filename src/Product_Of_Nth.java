import java.util.Scanner;

public class Product_Of_Nth {

        public static void main(String[]Args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a value:");
            int n = sc.nextInt();
            int Prod = 1;
            for (int i =1;i<=n;i++){
                Prod*=i;
            }
            System.out.println(Prod);
        }
    }



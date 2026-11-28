import java.util.Scanner;

public class Sum_Of_Set_Nth {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value");
        int n = sc.nextInt();
        int sum = 0;
        while(n>0){
            int r = n%10;
            sum+=r;
            n=n/10;
        }
            System.out.println(sum);
        }
    }


import java.util.Scanner;

public class Fact {
    public static void main(String[] Args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = sc.nextInt();
        int fact = 1;
        for (int i =1;i<=n;i++){
            fact*=i;
        }
        System.out.println(fact);        }
    }


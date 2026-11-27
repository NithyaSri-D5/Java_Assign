import java.util.Scanner;

public class Sum_Of_Nth {
    public static void main(String[]Args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value:");
        int n = sc.nextInt();
        int sum = 0;
        for (int i =1;i<=n;i++){
            sum+=i;
        }
        System.out.println(sum);
    }
}

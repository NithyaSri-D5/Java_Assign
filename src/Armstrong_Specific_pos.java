import java.util.Scanner;

public class Armstrong_Specific_pos {



        public static void main(String[]args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the lower and upper limit:");
            int l = sc.nextInt();
            int u = sc.nextInt();
            int pos =0;
            for (int i = l; i <= u; i++) {
                int n = i;
                int count = 0;
                int sum = 0;

                int temp = n;
                while (n > 0) {
                    n /= 10;
                    count++;
                }
                n = temp;
                while (n > 0) {
                    int r = n % 10;
                    sum = sum + (int) Math.pow(r, count);
                    n = n / 10;
                }
                if (temp == sum) {
                    pos++;
                    if(pos%3==0)
                        System.out.println("Armstrong number:" + temp);

                }
            }

        }
    }








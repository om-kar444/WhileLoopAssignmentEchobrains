import java.util.Scanner;
//Find the sum of Even numbers from n to 1 using the while loop
public class pgm5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int sum=0;
        int n = sc.nextInt();
        while(n>=0){
            if(n%2==0){
                sum+=n;
            }
            n--;
        }

        System.out.println(sum);

    }
}
import java.util.Scanner;
public class pgm6 {
    public static void main(String[] args) {
        //Print the number of digits in the number
        //Reverse a Given number
        // also find wheather the number is palindrome or not
        //Also Find the sum of the digits


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num= sc.nextInt();
        int org=num;
        int rev=0;
        int count=0;
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
            count++;
        }
        if(rev==org){
            System.out.println("it is Palundrome");
        }else{
            System.out.println("Not a palindrome");
        }
        System.out.println("The Reverse number is : "+rev);
        System.out.println("The number of the Digits is "+count);
    }
}

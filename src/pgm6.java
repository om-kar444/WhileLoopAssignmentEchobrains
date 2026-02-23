import java.util.Scanner;
public class pgm6{
    public static void main(String[] args){
        //Print the number of digits in the number
        //Reverse a Given number
        //Also find wheather the number is palindrome or not
        //Also find the sum of the Digits
        //Also find  the sum of even and odd digits
        System.out.println("Enter the Number:");
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int org=num;
        int rev=0;
        int sum=0;
        int evenSum=0;
        while(num>0){
            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;
            sum+=digit;
            if(digit%2==0) evenSum+=digit;
        }
        if(rev==org){
            System.out.println("The number is Palindrome ");
        }else{
            System.out.println("The number is not a palindrome");
        }
        System.out.println("The sum of the digits is :"+sum);
        System.out.println("The sum of the even digits is :"+evenSum);
        System.out.println("The sum of the odd digits is :"+(sum-evenSum));

    }
}
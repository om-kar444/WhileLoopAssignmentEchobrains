import java.util.Scanner;
public class pgm4{
    public static void main(String[] args){
        //Find the sum of even numbers from 1 to n using the While loop
        //Also Find the Number of the Even numbers
        //Also Find the Number of Odd numbers From 1 to N
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int n=sc.nextInt();
        int start=1;
        int sumOfEven=0;
        int numberOfOdd=0;
        int numberOfEven=0;
        int sumOfOdd=0;
        while(start<=n){
            if(start%2==0){
                sumOfEven+=start;
                numberOfEven++;
            }
            else{
                sumOfOdd+=start;
                numberOfOdd++;
            }
            start++;
        }
        System.out.println("The Sum of the Even Number is :"+sumOfEven);
        System.out.println("The Sum of the Odd Number is : "+sumOfOdd);
        System.out.println("The Number of the Even Number is :"+numberOfEven);
        System.out.println("The Number Of The Odd Number is : "+numberOfOdd);



    }
}
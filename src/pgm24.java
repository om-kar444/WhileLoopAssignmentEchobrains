//1)Find the Middle digit of the Number
// 2)Find the Last digit of the Number
// 3)Find the second  Digit of the Number
// 4)Find the Second last digit of the Number
import java.util.Scanner;
public class pgm24{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int middle_digit =0;
        int second_digit=0;
        int lastSecond_digit=0;
        int lastDigit=0;
        int count=0;

        int n = sc.nextInt();
        int temp=n;
        while(n>0){
            n = n/10;
            count++;
        }
        int length=count;
        System.out.println(count);

        while(count>0){
            int digit=temp%10;
            temp/=10;
            if(count==2){
                second_digit=digit;
            }
            if(count==(length/2)+1){
                middle_digit=digit;
            }
            if(count==length){
                lastDigit =digit;
            }
            if(count==length-1){
                lastSecond_digit=digit;
            }
            count--;

        }
        System.out.println( "The second digit is : "+second_digit);
        System.out.println("The last Digit is :"+lastDigit);
        System.out.println("The Middle Digit is : "+ middle_digit);
        System.out.println("The Second last Digit is : "+lastSecond_digit);
    }
}
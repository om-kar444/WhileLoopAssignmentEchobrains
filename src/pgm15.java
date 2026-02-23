//Find how many digits in a number are the prime
public class pgm15{
    public static void main(String[] args){
        //show how many prime digits are there in a given number
        int num=123456789;
        int count=0;
        int total=0;
        while(num>0){
            count=0;

            int digit=num%10;
            for(int i=1;i<=digit;i++){
                if(digit%i==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(digit+": is a prime number");
                total++;
            }
            num/=10;
        }
        System.out.println("The total prime numbers in a number is :"+total);
    }
}

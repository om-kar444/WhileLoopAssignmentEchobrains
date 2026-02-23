//1)Find wheather a number is prime or no

public class pgm14_1{
    public static void main(String[] args){
        int num=12;
        int count=0;
        for(int i=1;i<=num;i++){
            if(num%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("This is a prime number");
        }else{
            System.out.println("this is not a prime number");
        }
    }
}
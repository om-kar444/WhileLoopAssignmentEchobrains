//1)Find wheather a number is prime or no
//2)Find all the prime numbers from 1 to 100
public class pgm14_2{
    public static void main(String[] args){
        int total=0;
        int count=0;
        int n=100;
        for(int i=1;i<n;i++){
            count=0;
            for(int j=1;j<=i;j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==2){
                System.out.println(i+": This is a prime number");
                total++;
            }else{
                System.out.println(i+": this is not a prime number");
            }
        }
        System.out.println("The total Number of the primr number is:"+total);
    }
}
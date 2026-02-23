public class pgm3{
    public static void main(String[] args){
        //Find the sum of the even numbers from 1 to n using the while loop
        //Also find the number of even numbers
        int n=10;
        int count=0;
        int sum=0;
        int start=0;
        while(start<=n){
            if(start%2==0){
                sum+=start;
                count++;
            }
            start++;
        }
        System.out.println("The sum of the even number is :"+sum);
        System.out.println("The number of the even number is :"+count);
    }
}
public class pgm18{
    public static void main(String[] args){
        //write a program to find wheather a number is Strong number or no
        int num=145;
        int sum=0;
        int temp=num;
        while(num>0){
            int digit=num%10;
            int fact=1;
            int i=1;

            while(digit>0){
                fact=fact*i;
                i++;
                digit--;
            }
            sum+=fact;
            num/=10;
        }
        System.out.println("the value of the sum is :"+sum);
        if(temp==sum){
            System.out.println("This is a Strong Number");
        }else{
            System.out.println("This is Not a Strong Number");
        }
    }
}
public class pgm20{
    //How many neon numbers are there between 1 to 100
    public static void main(String[] args){
        int count=0;
        int start=1;
        int end=100;
        while(start<=end){
            int num=start;

            int square = num*num;

            int sum=0;
            while(square>0){
                int digit = square%10;
                sum+=digit;
                square/=10;
            }
            if(num==sum){
                System.out.println(num+": This is a Neon Number");
                count++;
            }else{
                System.out.println(num+": This is Not Neon Number");
            }


            start++;
        }
        System.out.println("The number of the Neon Numbers is :"+count);
    }
}

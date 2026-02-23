public class pgm19_1{
   //Find Wheather the number is Neon number or no
    public static void main(String[] args){
        int num=8;

        int square = num*num;

        int sum=0;
        while(square>0){
            int digit = square%10;
            sum+=digit;
            square/=10;
        }
        if(num==sum){
            System.out.println("This is a Neon Number");
        }else{
            System.out.println("This is Not Neon Number");
        }

    }
}

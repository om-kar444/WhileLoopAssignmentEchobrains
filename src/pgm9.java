public class pgm9 {
    public static void main(String[] args) {
        //Find the sum of a digits in a Given
        //Find the sum of even digitd
        //find the sum of the odd digits
        int num=12330;
        int sum=0;
        int sumOfeven=0;
        int sumOfOdd=0;

        while (num>0){
            int digit = num%10;
            sum+=digit;
            if(digit%2==0) sumOfeven+=digit;
            if (digit%2!=0) sumOfOdd+=digit;
            num/=10;
        }

        System.out.println(sum);
        System.out.println(sumOfOdd);
        System.out.println(sumOfeven);
    }
}

public class pgm8 {
    public static void main(String[] args) {
        //Find the products of a digits in a Given
        //Find the product of even digitd
        //find the product of the odd digits
        int num=1233;
        int product=1;
        int productOfeven=1;
        int productOfOdd=1;

        while (num>0){
            int digit = num%10;
            product*=digit;
            if(digit%2==0) productOfeven*=digit;
            if (digit%2!=0) productOfOdd*=digit;
            num/=10;


        }
        System.out.println(product);
        System.out.println(productOfeven);
        System.out.println(productOfOdd);
    }
}

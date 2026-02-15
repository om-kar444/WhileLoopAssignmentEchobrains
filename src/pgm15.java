public class pgm15 {
    public static void main(String[] args) {
        //show how many prime digits are there in a given number
        int num = 444;
        int count=0;
        int numOfPrime=0;
        while(num>0) {
            int digit = num % 10;
               count=0;
            for (int i = 1; i <= digit; i++) {
                if (digit % i == 0) {
                    count++;
                }
            }
            if (count == 2) {
                numOfPrime++;
            }
            num=num/10;
        }
        System.out.println("the numbers of digits which are prime are : "+numOfPrime);
    }


}

public class pgm13 {
    public static void main(String[] args) {
        //Printing the largest even number from a given number
        int max=-1;
        int num = 123457;
        while(num>0){
            int digit = num%10;
            if(digit%2==0) {
                if (digit > max){
                    max=digit;
                }
            }

            num=num/10;
        }
        System.out.println("The max number is : "+max);
    }
}

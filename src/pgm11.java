public class pgm11 {
    public static void main(String[] args){
        long num = 1223479234713189L;

        int max = -1;
        int secondMax = -1;
        int thirdMax = -1;

        while(num > 0){
            int digit = (int)(num % 10);

            if(digit > max){
                thirdMax = secondMax;
                secondMax = max;
                max = digit;
            }
            else if(digit < max && digit > secondMax){
                thirdMax = secondMax;
                secondMax = digit;
            }
            else if(digit < secondMax && digit > thirdMax){
                thirdMax = digit;
            }

            num /= 10;
        }

        System.out.println("Largest: " + max);
        System.out.println("Second Largest: " + secondMax);
        System.out.println("Third Largest: " + thirdMax);
    }
}


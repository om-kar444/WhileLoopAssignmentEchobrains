public class pgm11 {
    //Find the First and third largest digit in a number
    public static void main(String[] args) {

        long num = 12234792347131L;

        int max = -1;
        int secondMax = -1;
        int thirdMax=-1;

        while (num > 0) {

            int digit = (int)num % 10;

            // Case 1: New biggest number found
            if (digit > max) {
                thirdMax=max;
                secondMax = max;
                max = digit;
            }

            // Case 2: Between max and secondMax
            else if (digit < max  && digit > secondMax ) {
                thirdMax=secondMax;
                secondMax = digit;
            }

            num = num / 10;
        }

        System.out.println("Largest: " + max);
        System.out.println("Second Largest: " + secondMax);
        System.out.println("The Thrird Largest : "+thirdMax);
    }
}

public class pgm12 {

    public static void main(String[] args) {

        long num = 12234792347131L;

        int min = 10;
        int secondMin = 10;
        int thirdMin = 10;

        while (num > 0) {

            int digit = (int)(num % 10);

            // Case 1: New smallest digit found
            if (digit < min) {
                thirdMin = secondMin;
                secondMin = min;
                min = digit;
            }

            // Case 2: Between min and secondMin
            else if (digit > min && digit < secondMin) {
                thirdMin = secondMin;
                secondMin = digit;
            }

            // Case 3: Between secondMin and thirdMin
            else if (digit > secondMin && digit < thirdMin) {
                thirdMin = digit;
            }

            num = num / 10;
        }

        System.out.println("Smallest: " + min);
        System.out.println("Second Smallest: " + secondMin);
        System.out.println("Third Smallest: " + thirdMin);
    }
}

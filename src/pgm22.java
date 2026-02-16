public class pgm22 {
    public static void main(String[] args) {

        int n = 10000;
        int count2 = 0;
        int start = 1;

        while (start <= n) {

            int temp1 = start;
            int totalSum = 0;
            int count = 0;

            // Step 1: Count digits
            while (temp1 != 0) {
                count++;
                temp1 /= 10;
            }

            temp1 = start;

            // Step 2: Calculate sum of digits^count
            while (temp1 != 0) {
                int last = temp1 % 10;

                int pow = 1;
                for (int i = 1; i <= count; i++) {
                    pow = pow * last;
                }

                totalSum += pow;
                temp1 /= 10;
            }

            // Step 3: Compare
            if (start == totalSum) {
                System.out.println(start + " is an Armstrong number");
                count2++;
            }

            start++;
        }

        System.out.println("Total Armstrong numbers: " + count2);
    }
}

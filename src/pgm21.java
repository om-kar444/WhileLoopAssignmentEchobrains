public class pgm21 {
    public static void main(String[] args) {

        // Armstrong number example: 153

        int num = 153;
        int temp1 = num;
        int totalSum = 0;
        int count = 0;

        // Step 1: Count digits
        while (temp1 != 0) {
            count++;
            temp1 /= 10;
        }

        temp1 = num;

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
        if (num == totalSum) {
            System.out.println("This is an Armstrong number");
        } else {
            System.out.println("This is not an Armstrong number");
        }
    }
}

public class pgm20 {
    public static void main(String[] args) {
//How many neon numbers are there betweeb 1 to 100000
        int start = 1;
        int num = 100000;

        while (start < num) {

            int square = start * start;
            int temp = square;
            int sum = 0;

            while (square > 0) {
                int digit = square % 10;
                sum += digit;
                square = square / 10;
            }

            if (sum == start) {
                System.out.println(start + " is a Neon number");
            }

            start++;
        }
    }
}

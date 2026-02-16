public class pgm18 {
    public static void main(String[] args) {

        int num = 145;
        int num1 = num;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;

            int i = 1;
            int fact = 1;

            while (i <= digit) {
                fact = fact * i;
                i++;
            }

            sum += fact;
            num = num / 10;
        }

        if (sum == num1) {
            System.out.println("This is a Strong number");
        } else {
            System.out.println("This is not a Strong number");
        }
    }
}

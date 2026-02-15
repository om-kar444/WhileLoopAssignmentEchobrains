public class pgm14 {
    public static void main(String[] args) {

        int p = 3;   // base
        int q = 4;   // exponent

        int result = 1;

        while (q > 0) {
            result = result * p;
            q--;
        }

        System.out.println("p^q = " + result);
    }
}

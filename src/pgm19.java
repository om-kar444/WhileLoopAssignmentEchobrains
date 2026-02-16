public class pgm19{
    public static void main(String[] args) {
        //Neon number : Square of the number is equal to sum of the squared number
        int num=9;
        int square=num*num;
        int temp=square;


        int sum=0;


            while (square > 0) {
                int digit = square % 10;
                sum += digit;
                square = square / 10;

            }
            System.out.println("The square is :" + temp);
            if (sum == num) {

                System.out.println("The number is the Neon number");
            } else {
                System.out.println("It is not the neon number");
            }

        }

    }


public class pgm5 {
    public static void main(String[] args) {
        //Find the sum of even numbers from n to 1 using the while loop
        int n=10;

        int sum=0;

        while(n>0){
//            System.out.println(start);
//            start++;
            if(n%2==0){
                sum+=n;
                System.out.println(n);
                n--;

            }
            else {
                n--;
            }

        }
        System.out.println("The sum of all the even numbers frrom n to 1 using the while loop is  : "+sum);
    }
}
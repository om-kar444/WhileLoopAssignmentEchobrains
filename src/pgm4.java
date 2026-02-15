public class pgm4 {
    public static void main(String[] args) {
        //Find the sum of odd numbers from 1 to n using the while loop
        int n=10;
        int start=1;
        int sum=0;

        while(start<=n){
//            System.out.println(start);
//            start++;
            if(start%2!=0){
                sum+=start;
                System.out.println(start);
                start++;

            }
            else {
                start++;
            }

        }
        System.out.println("The sum of all the odd numbers using the while loop is  : "+sum);
    }
}
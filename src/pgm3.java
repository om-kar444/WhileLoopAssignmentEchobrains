public class pgm3 {
    public static void main(String[] args) {
        //Find the sum of even numbers from 1 to n using the while loop
        //also find the number of even numbers
        int n=10;
        int start=1;
        int sum=0;
        int count=0;


        while(start<=n){
//            System.out.println(start);
//            start++;
            if(start%2==0){
                sum+=start;
                System.out.println(start);
                start++;
                count++;

            }
            else {
                start++;
            }

        }
        System.out.println("The sum of all the even numbers using the while loop is  : "+sum);
        System.out.println("The number of even number is : "+count);
    }
}

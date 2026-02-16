public class pgm17 {
    public static void main(String[] args) {
        //Harshad Number
        int num=152;
        int num2=num;
        int sum=0;
        while(num>0){
            int digit=num%10;
            sum+=digit;
            num=num/10;
        }
        System.out.println(sum);
        if(num2 % sum==0){
            System.out.println("It is a Harshad number");
        }else{
            System.out.println("Not a Harshad number");
        }
    }
}

public class pgm7 {
    public static void main(String[] args) {
    //Find the number of 2s present the Given number
        int num=22233222;
        int count=0;
        while(num>0){
            int digit= num%10;
            if(digit==2) {count++;}
            num=num/10;
        }
        System.out.println(count);
    }
}

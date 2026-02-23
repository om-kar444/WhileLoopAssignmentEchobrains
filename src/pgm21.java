public class pgm21{
    public static void main(String[] args){
        int num=153;
        int sum=0;
        int count=0;
        int temp=num;
        int temp2=num;
        while(num>0){
            int digit=num%10;
            count++;
            num/=10;
        }
        while(temp>0){
            int digit=temp%10;
            sum+=Math.pow(digit,count);
            temp/=10;
        }
        if(sum==temp2 ){
            System.out.println("This is Amstring Number");
        }else{
            System.out.println("This is Not an Amstrong Number");
        }

    }
}

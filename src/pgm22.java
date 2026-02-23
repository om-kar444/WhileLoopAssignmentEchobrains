public class pgm22{
    //Find the Total Amngstrong Number till 10000
    public static void main(String[] args){
        int start=1;
        int end=10000;
        int amstringCount=0;
        while(start<=end){

            int num=start;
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
                sum+=(int)Math.pow(digit,count);//Return double
                temp/=10;
            }
            if(sum==temp2 ){
                amstringCount++;
            }
            start++;
        }

        System.out.println("The total Number of the Amstring Numbers is :"+amstringCount);
    }
}

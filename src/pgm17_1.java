public class pgm17_1{
    public static void main(String[] args){
        int num=4;
        int fact=1;
        int i=1;
        while(num>0){
            fact=fact*i;
            i++;
            num--;
        }
        System.out.println(fact);
    }
}

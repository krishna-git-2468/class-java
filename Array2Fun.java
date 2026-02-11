public class Array2Fun {
    public static void main(String[] args){
        int num[] = {10,20,30,40,50};
        int sum = Add(num);
        System.out.println("Sum of the num :"+sum);
    }
    public static int Add(int[] array){
        int sum=0;
        for(int num:array){
            sum+=num;
        }
        return sum;
    } 
}

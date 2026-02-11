public class overLoading {
    public void sum(int a,int b){
        System.out.println("Sum of two numbers :"+(a+b));
    }
    public void sum(int x,int y,int z){
        System.out.println("Sum of three numbers :"+ (x+y+z));
    }
    public void name(String a,String b){
        System.out.println("My friend name is :"+ a+" "+b);
    }
    public static void main(String[] args){
        overLoading obj = new overLoading();
        obj.sum(10,20);
        obj.sum(4,5,6);
        obj.name("Harsh","Patel");
    }
}

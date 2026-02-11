class parent{
    public void sum(int a,int b){
        System.out.println("Sum of two numbers :"+ (a+b));
    }
}

class child extends parent{
    public void sum(String x,String y){
        System.out.println(x+y);
    }
}

public class overRiding2 {
    public static void main(String[] args){
        parent obj = new child();
        obj.sum(10,20);
        obj.sum("50","60");     
    }
}

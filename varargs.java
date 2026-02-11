class Var{
    static void fun(int... a){
        System.out.println("Number of args :"+a.length);
        for(int i:a){
            System.out.print(i+" ");
        }
        System.out.println();
    }
}

class varargs {
    public static void main(String[] args){
        Var.fun(100);
        Var.fun(1,2,3,4,5);
        Var.fun();
    }
}

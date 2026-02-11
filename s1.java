class Counter{
    static int staticIncreament = 0;
    int nonStaticIncreament = 0;
    Counter(){
        staticIncreament++;
        nonStaticIncreament++;
    }
    static void show(){
        System.out.println("Static Increament: " + staticIncreament);
    }

    void print(){
        System.out.println("Non-Static Increament: " + nonStaticIncreament);
    }
}
public class s1
{ 
    public static void main(String[] args) {
        Counter c1 = new Counter();
        c1.print();
        Counter.show();

        Counter c2 = new Counter();
        c2.print();
        Counter.show();

        Counter c3 = new Counter();
        c3.print();
        Counter.show();
    }
}
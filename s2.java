class Counter{
    int sub1;
    int sub2;

    public void memberFun(){
        System.out.println("Subject 1: " + sub1);
        System.out.println("Subject 2: " + sub2); 
    }
}
class s2 {
    public static void main(String[] args){
        Counter c = new Counter();
        c.sub1 = 90;
        c.sub2 = 80;
        c.memberFun();

    }
}
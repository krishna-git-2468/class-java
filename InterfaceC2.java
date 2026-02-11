interface a{
    public void makeSound(String a);
}
interface b{
    public void makeSound(int b);
}
class c implements a,b{
    public void makeSound(String a){
        System.out.println(a);
    }
    public void makeSound(int b){
        System.out.println(b);
    }
}

public class InterfaceC2 {
  public static void main(String[] args){
    c obj = new c();
    obj.makeSound("Sanika");
    obj.makeSound(29);
  }  
}

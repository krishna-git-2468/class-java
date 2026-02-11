interface cat{
    public void MakeSound1();
}
interface dog{
    public void MakeSound2();
}

class Animal implements cat,dog {
    public void MakeSound1(){
        System.out.println("Meam.....");
    }
    public void MakeSound2(){
        System.out.println("Boww.....");
    }
}

public class InterfaceC {
    public static void main(String[] args){
        Animal obj1 = new Animal();
        obj1.MakeSound1();
        obj1.MakeSound2();
    }
}

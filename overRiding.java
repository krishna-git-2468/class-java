class parent{
    public void show(){
        System.out.println("I'm parent class");
    }
}
class child extends parent{
    @Override
    public void show(){
        super.show();
        System.out.println("I'm child class");
    }
}

public class overRiding {
    public static void main(String[] args){
        parent obj = new child();
        obj.show();
    }
}

enum Day{
    MONDAY,TUESDAY,WEDNSDAY,THURSDAY,FRIDAY,SUNDAY
}
public class enumurateFor {
    public static void main(String[] args){
        for(Day d:Day.values()){
            System.out.println(d);
        }
    }
}

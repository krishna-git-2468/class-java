enum Day{
    SUNDAY,MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY
}

class enumurateCon {
    public static void main(String[] args){
        Day d = Day.SATURDAY;

        if(d == Day.SATURDAY || d == Day.SUNDAY) {
            System.out.println("Holiday");
        }
        else{
            System.out.println("Working Day");
        }
    }
}
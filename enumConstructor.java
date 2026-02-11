enum Day {
    MONDAY(8),
    TUESDAY(8),
    SUNDAY(0);

    int workingHours;

    Day(int hours) {
        this.workingHours = hours;
    }

    int getWorkingHours() {
        return workingHours;
    }
}

class enumConstructor {
    public static void main(String[] args) {
        Day d = Day.SUNDAY;
        System.out.println(d.getWorkingHours());
    }
}

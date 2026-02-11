import java.util.Scanner;

class Student{
    int id;
    String name;
    String domain;
    int semister;

    public void get()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter ID: ");
        id = sc.nextInt();
        System.out.println("Enter Name: ");
        name = sc.next();
        System.out.println("Enter Domain: ");
        domain = sc.next();
        System.out.println("Enter Semister: ");
        semister = sc.nextInt();
    }
    public void print()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Domain: " + domain);
        System.out.println("Semister: " + semister);
    }
}

class marks extends Student
{
    Scanner sc = new Scanner(System.in);
    int sub1;
    int sub2;
    int sub3;   
    int sub4;
    int sub5;

    public void sum()
    {
        int total = sub1 + sub2 +sub3 + sub4 +sub5;
        System.out.println("Total Marks: " + total);
    }
}

class Result extends marks{
    public void avg(){
        float average = (sub1 + sub2 +sub3 +sub4 +sub5)/5;
        System.out.println("Average Marks: " + average);
    }
}

public class s3{
    public static void main(String[] args){
        Result r = new Result();
        r.get();
        System.out.println("Enter marks of 5 subjects: ");
        r.sub1 = r.sc.nextInt();
        r.sub2 = r.sc.nextInt();
        r.sub3 = r.sc.nextInt();
        r.sub4 = r.sc.nextInt();
        r.sub5 = r.sc.nextInt();
        r.print();
        r.sum();
        r.avg();
    }
}
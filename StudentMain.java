class Student {
    String name;
    int rollNo;
    String branch;
    double cgpa;

    void display() {
        System.out.println("Name   : " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Branch : " + branch);
        System.out.println("CGPA   : " + cgpa);
        System.out.println("----------------------");
    }
}

public class StudentMain {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Arun";
        s1.rollNo = 101;
        s1.branch = "CSE";
        s1.cgpa = 8.4;

        Student s2 = new Student();
        s2.name = "Priya";
        s2.rollNo = 102;
        s2.branch = "IT";
        s2.cgpa = 8.9;

        Student s3 = new Student();
        s3.name = "Karthik";
        s3.rollNo = 103;
        s3.branch = "ECE";
        s3.cgpa = 7.8;

        s1.display();
        s2.display();
        s3.display();
    }
}

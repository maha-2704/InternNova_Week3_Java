class Employee {
    int id;
    String name;
    String dept;
    double salary;

    // default constructor
    Employee() {
        id = 0;
        name = "Not Assigned";
        dept = "Not Assigned";
        salary = 0;
    }

    // parameterized constructor
    Employee(int i, String n, String d, double s) {
        id = i;
        name = n;
        dept = d;
        salary = s;
    }

    void display() {
        System.out.println("ID         : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Department : " + dept);
        System.out.println("Salary     : " + salary);
        System.out.println();
    }
}

public class EmployeeMain {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(201, "Divya", "HR", 35000);

        System.out.println("Using default constructor:");
        e1.display();

        System.out.println("Using parameterized constructor:");
        e2.display();
    }
}

class Employee {
    String name;
    int empId;
    double salary;

    Employee(String name, int empId, double salary) {
        this.name = name;
        this.empId = empId;
        this.salary = salary;
    }

    void showDetails() {
        System.out.println("Name   : " + name);
        System.out.println("ID     : " + empId);
        System.out.println("Salary : " + salary);
    }
}

class Developer extends Employee {
    String language;

    Developer(String name, int empId, double salary, String language) {
        super(name, empId, salary);
        this.language = language;
    }

    void writeCode() {
        System.out.println(name + " is writing code in " + language);
    }
}

class Manager extends Employee {
    int teamSize;

    Manager(String name, int empId, double salary, int teamSize) {
        super(name, empId, salary);
        this.teamSize = teamSize;
    }

    void conductMeeting() {
        System.out.println(name + " is taking a meeting with " + teamSize + " members");
    }
}

public class InheritanceMain {
    public static void main(String[] args) {
        Developer d = new Developer("Vignesh", 301, 50000, "Java");
        Manager m = new Manager("Lakshmi", 302, 70000, 8);

        System.out.println("--- Developer ---");
        d.showDetails();
        d.writeCode();

        System.out.println();
        System.out.println("--- Manager ---");
        m.showDetails();
        m.conductMeeting();
    }
}

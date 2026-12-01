package Inheritance;

public class Employees {
    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Rahul", 30000);

        HR h1 = new HR(102, "Priya", 35000,
                5000, "Campus Recruitment");

        Admin a1 = new Admin(103, "Amit", 40000,
                3000, "Office Management");

        SalesManager s1 = new SalesManager(104, "Shubham", 50000,
                8000, 6000);

        System.out.println("===== EMPLOYEE DETAILS =====");
        e1.display();

        System.out.println("\n===== HR DETAILS =====");
        h1.display();

        System.out.println("\n===== ADMIN DETAILS =====");
        a1.display();

        System.out.println("\n===== SALES MANAGER DETAILS =====");
        s1.display();
    }
}


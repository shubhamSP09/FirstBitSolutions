package ObjectClass;

import Inheritance.Employee;

class ToString {
    static void main(String[] args) {
//        Employee e1 = new Employee(101, "shubham", 50000);
        Employee e1 = new HR(102, "Shubham", 50000, 3000, "Employee");

        System.out.println(e1.toString());

        System.out.println();
        System.out.println(e1);;
    }
}

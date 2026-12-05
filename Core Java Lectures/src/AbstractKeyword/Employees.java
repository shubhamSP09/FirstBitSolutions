package AbstractKeyword;
class Employees {
    public static void main(String[] args) {

        Employee e1;

        e1 = new HR(102, "Priya", 35000,
                5000, "Campus Recruitment");

        System.out.println("===== EMPLOYEE DETAILS =====");
        e1.display();

        e1 = new Admin(103, "Amit", 40000,
                3000, "Office Management");

        System.out.println("===== EMPLOYEE DETAILS =====");
        e1.display();

        e1 = new SalesManager(104, "Shubham", 50000,
                8000, 6000);

        System.out.println("===== EMPLOYEE DETAILS =====");
        e1.display();
    }
}


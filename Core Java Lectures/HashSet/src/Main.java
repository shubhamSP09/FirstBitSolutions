import java.util.HashSet;
import java.util.TreeSet;

class Employee implements Comparable<Employee>{
    int empId;
    String name;
    double salary;

    public Employee() {
        this.empId = 0;
        this.name = "NA";
        this.salary = 0;
    }

    public Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void display() {
        System.out.println("Employee ID = " + this.empId);
        System.out.println("Name = " + this.name);
        System.out.println("Salary = " + this.salary);
    }

    @Override
    public int compareTo(Employee o) {
        System.out.println("In compareTo");
        return this.empId - o.empId;
    }

    @Override
    public boolean equals(Object obj) {
        System.out.println("in equal");
        Employee e1 = (Employee)obj;
        if(e1.empId == this.empId) {
            return true;
        }else {
            return false;
        }

    }

    @Override
    public int hashCode() {

        return this.empId;
    }

    @Override
    public String toString() {
        return "Id: " + this.empId +"\nName: " + this.name + "\nsalary: " + this.salary + "\n";
    }
}

class Main {
    static void main(String[] args) {
        HashSet<Employee> tree = new HashSet<>();
        tree.add(new Employee(101, "shubham", 500000));
        tree.add(new Employee(103, "shyam", 500000));
        tree.add(new Employee(101, "Datta", 500000));
        tree.add(new Employee(104, "Raghav", 500000));
        tree.add(new Employee(109, "Swanand", 500000));
        System.out.println(tree.contains(new Employee(109, "Swanand", 500000)) );
        System.out.println(tree);

    }
}
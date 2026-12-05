import java.util.ArrayList;

class Employee {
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
    public boolean equals(Object obj) {
        System.out.println("In equals method");
        Employee e1 = (Employee)obj;

        if(e1.empId == this.empId){
            return true;
        } else {
            return false;
        }
    }
}



class  Main {
    static void main(String[] args) {
        ArrayList<Employee> arr = new <Employee>ArrayList();
        arr.add(new Employee(101, "Shubham", 50000));
        arr.add(new Employee(102, "Shyam", 50000));

//        System.out.println(arr.contains(new Employee(102, "Shyam", 50000)));

        for(int i = 0; i < arr.size(); i++) {
            if (arr.get(i).empId == 102){
                System.out.println(i);
            }
        }
    }
}
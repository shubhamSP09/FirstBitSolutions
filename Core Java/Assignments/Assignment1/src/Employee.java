
class Employee
{
    int id;
    String name;
    double salary;

    Employee()
    {
        id = 0;
        name = "Unknown";
        salary = 0;
    }

    Employee(int id, String name, double salary)
    {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void setId(int id)
    {
        this.id = id;
    }

    int getId()
    {
        return id;
    }

    void setName(String name)
    {
        this.name = name;
    }

    String getName()
    {
        return name;
    }

    void setSalary(double salary)
    {
        this.salary = salary;
    }

    double getSalary()
    {
        return salary;
    }

    void display()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public String toString()
    {
        return id + " " + name + " " + salary;
    }
}

class Test4 {
    public static void main(String args[])
    {
        Employee e1 = new Employee();
        Employee e2 = new Employee(101, "Rahul", 30000);

        e1.setId(102);
        e1.setName("Amit");
        e1.setSalary(35000);

        e1.display();
        System.out.println(e2);

        System.out.println("Hashcode: " + e1.hashCode());
        System.out.println("Hashcode: " + e2.hashCode());
    }
}

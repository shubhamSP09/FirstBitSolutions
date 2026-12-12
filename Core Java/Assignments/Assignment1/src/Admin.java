
class Admin
{
    int id;
    String name;
    double salary;
    double allowance;

    Admin()
    {
        id = 0;
        name = "Unknown";
        salary = 0;
        allowance = 0;
    }

    Admin(int id, String name, double salary, double allowance)
    {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.allowance = allowance;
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

    void setAllowance(double allowance)
    {
        this.allowance = allowance;
    }

    double getAllowance()
    {
        return allowance;
    }

    void display()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Allowance: " + allowance);
    }

    public String toString()
    {
        return id + " " + name + " " + salary + " " + allowance;
    }
}

class Test7
{
    public static void main(String args[])
    {
        Admin a1 = new Admin();
        Admin a2 = new Admin(101, "Amit", 35000, 5000);

        a1.setId(102);
        a1.setName("Rohit");
        a1.setSalary(40000);
        a1.setAllowance(6000);

        a1.display();
        System.out.println(a2);

        System.out.println("Hashcode: " + a1.hashCode());
        System.out.println("Hashcode: " + a2.hashCode());
    }
}

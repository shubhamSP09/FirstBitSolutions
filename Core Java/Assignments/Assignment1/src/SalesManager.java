
class SalesManager
{
    int id;
    String name;
    double salary;
    double incentive;
    double target;

    SalesManager()
    {
        id = 0;
        name = "Unknown";
        salary = 0;
        incentive = 0;
        target = 0;
    }

    SalesManager(int id, String name, double salary,
                 double incentive, double target)
    {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.incentive = incentive;
        this.target = target;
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

    void setIncentive(double incentive)
    {
        this.incentive = incentive;
    }

    double getIncentive()
    {
        return incentive;
    }

    void setTarget(double target)
    {
        this.target = target;
    }

    double getTarget()
    {
        return target;
    }

    void display()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Incentive: " + incentive);
        System.out.println("Target: " + target);
    }

    public String toString()
    {
        return id + " " + name + " " + salary
                + " " + incentive + " " + target;
    }
}

class Test6
{
    public static void main(String args[])
    {
        SalesManager s1 = new SalesManager();
        SalesManager s2 = new SalesManager(
                101, "Rahul", 50000, 5000, 100000);

        s1.setId(102);
        s1.setName("Amit");
        s1.setSalary(55000);
        s1.setIncentive(6000);
        s1.setTarget(150000);

        s1.display();
        System.out.println(s2);

        System.out.println("Hashcode: " + s1.hashCode());
        System.out.println("Hashcode: " + s2.hashCode());
    }
}

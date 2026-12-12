
class HR
{
    int id;
    String name;
    double salary;
    double commission;

    HR()
    {
        id = 0;
        name = "Unknown";
        salary = 0;
        commission = 0;
    }

    HR(int id, String name, double salary, double commission)
    {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.commission = commission;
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

    void setCommission(double commission)
    {
        this.commission = commission;
    }

    double getCommission()
    {
        return commission;
    }

    void display()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Commission: " + commission);
    }

    public String toString()
    {
        return id + " " + name + " " + salary + " " + commission;
    }
}

class Test5
{
    public static void main(String args[])
    {
        HR h1 = new HR();
        HR h2 = new HR(101, "Priya", 40000, 5000);

        h1.setId(102);
        h1.setName("Sneha");
        h1.setSalary(45000);
        h1.setCommission(6000);

        h1.display();
        System.out.println(h2);

        System.out.println("Hashcode: " + h1.hashCode());
        System.out.println("Hashcode: " + h2.hashCode());
    }
}

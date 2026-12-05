package ObjectClass;

public class Employee {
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

    @Override
    public String toString() {
        return "Id : " + this.empId + "\nName: " + this.name + "\nsalary: " + this.salary + "\n";
    }

    public void display() {
        System.out.println("Employee ID = " + this.empId);
        System.out.println("Name = " + this.name);
        System.out.println("Salary = " + this.salary);
    }
}

class HR extends Inheritance.Employee {
    double incentive;
    String recruitmentType;

    public HR() {
        super();
        this.incentive = 0;
        this.recruitmentType = "NA";
    }

    public HR(int empId, String name, double salary,
              double incentive, String recruitmentType) {

        super(empId, name, salary);
        this.incentive = incentive;
        this.recruitmentType = recruitmentType;
    }

    public void setIncentive(double incentive) {
        this.incentive = incentive;
    }

    public void setRecruitmentType(String recruitmentType) {
        this.recruitmentType = recruitmentType;
    }

    public double getIncentive() {
        return incentive;
    }

    public String getRecruitmentType() {
        return recruitmentType;
    }

    @Override
    public String toString() {
        return super.toString() + "Incentive = " + this.incentive + "\nRecruitment Type = " + this.recruitmentType + "\n";
    }

    public void display() {
        super.display();
        System.out.println("Incentive = " + this.incentive);
        System.out.println("Recruitment Type = " + this.recruitmentType);
    }
}

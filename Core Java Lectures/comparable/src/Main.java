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
}

class HR extends Employee {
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

    public void display() {
        super.display();
        System.out.println("Incentive = " + this.incentive);
        System.out.println("Recruitment Type = " + this.recruitmentType);
    }
}

class Admin extends Employee {
    double allowance;
    String adminRole;

    public Admin() {
        super();
        this.allowance = 0;
        this.adminRole = "NA";
    }

    public Admin(int empId, String name, double salary,
                 double allowance, String adminRole) {

        super(empId, name, salary);
        this.allowance = allowance;
        this.adminRole = adminRole;
    }

    public void setAllowance(double allowance) {
        this.allowance = allowance;
    }

    public void setAdminRole(String adminRole) {
        this.adminRole = adminRole;
    }

    public double getAllowance() {
        return allowance;
    }

    public String getAdminRole() {
        return adminRole;
    }

    public void display() {
        super.display();
        System.out.println("Allowance = " + this.allowance);
        System.out.println("Admin Role = " + this.adminRole);
    }
}

class SalesManager extends Employee {
    double commission;
    double incentive;

    public SalesManager() {
        super();
        this.commission = 0;
        this.incentive = 0;
    }

    public SalesManager(int empId, String name, double salary,
                        double commission, double incentive) {

        super(empId, name, salary);
        this.commission = commission;
        this.incentive = incentive;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }

    public void setIncentive(double incentive) {
        this.incentive = incentive;
    }

    public double getCommission() {
        return commission;
    }

    public double getIncentive() {
        return incentive;
    }

    public void display() {
        super.display();
        System.out.println("Commission = " + this.commission);
        System.out.println("Incentive = " + this.incentive);
    }
}




class  Main {

    static void main(String[] args) {
        Employee e1 = new SalesManager(101, "shubham", 50000, 7000, 2000);
        showEmployees(e1);
    }

    public static void showEmployees(Employee e1) {
        System.out.println(e1.empId);
        System.out.println(e1.name);
        System.out.println(e1.salary);
        if(e1 instanceof SalesManager) {
            SalesManager s1 = (SalesManager)e1;
            System.out.println(s1.commission);
            System.out.println(s1.incentive);
        }
    }
}
package Inheritance;

public class Students {
    int FRN;
    String name;
    double distanceCovered;
    public Students() {
        this.FRN = 0;
        this.name = "NA";
        this.distanceCovered = 0;
    }

    public Students(int FRN, String name, double distanceCovered) {
        this.FRN = FRN;
        this.name = name;
        this.distanceCovered = distanceCovered;
    }

    public void setFRN(int FRN) {
        this.FRN = FRN;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDistanceCovered(double distanceCovered) {
        this.distanceCovered = distanceCovered;
    }

    public int getFRN() {
        return FRN;
    }

    public String getName() {
        return name;
    }

    public double getDistanceCovered() {
        return distanceCovered;
    }

    public void display() {
        System.out.println("FRN = " + this.FRN);
        System.out.println("Name = " + this.name);
        System.out.println("Distance Covered = " + this.distanceCovered);
    }
}

class PlacedStudents extends Students {
    String companyName;
    String designation;

    public PlacedStudents(String companyName, String designation) {
        super();
        this.companyName = companyName;
        this.designation = designation;
    }

    public PlacedStudents(int FRN, String name, double distanceCovered, String companyName, String designation) {
        super(FRN, name, distanceCovered);
        this.companyName = companyName;
        this.designation = designation;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getDesignation() {
        return designation;
    }

    public void display() {
        super.display();
        System.out.println("Company = " + this.companyName);
        System.out.println("Designation = " + this.designation);
    }
}

class Main {
    static void main(String[] args) {
        Students s1 = new Students(101, "shubham", 200);
        PlacedStudents p1 = new PlacedStudents(102, "shyam", 300, "infosis", "SDA");

        s1.display();
        System.out.println();
        p1.display();
    }
}
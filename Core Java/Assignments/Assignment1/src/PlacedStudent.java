
class PlacedStudent
{
    int frn;
    String studentName;
    double distanceCovered;
    String companyName;
    String designation;

    PlacedStudent()
    {
        frn = 0;
        studentName = "Unknown";
        distanceCovered = 0;
        companyName = "Not Placed";
        designation = "Not Assigned";
    }

    PlacedStudent(int frn, String studentName, double distanceCovered,
                  String companyName, String designation)
    {
        this.frn = frn;
        this.studentName = studentName;
        this.distanceCovered = distanceCovered;
        this.companyName = companyName;
        this.designation = designation;
    }

    void setFrn(int frn)
    {
        this.frn = frn;
    }

    int getFrn()
    {
        return frn;
    }

    void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }

    String getStudentName()
    {
        return studentName;
    }

    void setDistanceCovered(double distanceCovered)
    {
        this.distanceCovered = distanceCovered;
    }

    double getDistanceCovered()
    {
        return distanceCovered;
    }

    void setCompanyName(String companyName)
    {
        this.companyName = companyName;
    }

    String getCompanyName()
    {
        return companyName;
    }

    void setDesignation(String designation)
    {
        this.designation = designation;
    }

    String getDesignation()
    {
        return designation;
    }

    void display()
    {
        System.out.println("FRN: " + frn);
        System.out.println("Student Name: " + studentName);
        System.out.println("Distance: " + distanceCovered);
        System.out.println("Company: " + companyName);
        System.out.println("Designation: " + designation);
    }

    public String toString()
    {
        return frn + " " + studentName + " " + distanceCovered
                + " " + companyName + " " + designation;
    }
}

class Test3
{
    public static void main(String args[])
    {
        PlacedStudent p1 = new PlacedStudent();
        PlacedStudent p2 = new PlacedStudent(
                101, "Rahul", 5.5, "TCS", "Developer");

        p1.setFrn(102);
        p1.setStudentName("Amit");
        p1.setDistanceCovered(6.5);
        p1.setCompanyName("Infosys");
        p1.setDesignation("Tester");

        p1.display();
        System.out.println(p2);

        System.out.println("Hashcode: " + p1.hashCode());
        System.out.println("Hashcode: " + p2.hashCode());
    }
}

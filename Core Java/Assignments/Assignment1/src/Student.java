
class Student
{
    int frn;
    String studentName;
    double distanceCovered;

    Student()
    {
        frn = 0;
        studentName = "Unknown";
        distanceCovered = 0;
    }

    Student(int frn, String studentName, double distanceCovered)
    {
        this.frn = frn;
        this.studentName = studentName;
        this.distanceCovered = distanceCovered;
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

    void display()
    {
        System.out.println("FRN: " + frn);
        System.out.println("Student Name: " + studentName);
        System.out.println("Distance Covered: " + distanceCovered);
    }

    public String toString()
    {
        return frn + " " + studentName + " " + distanceCovered;
    }
}

class Test2
{
    public static void main(String args[])
    {
        Student s1 = new Student();
        Student s2 = new Student(101, "Rahul", 5.5);

        s1.setFrn(102);
        s1.setStudentName("Amit");
        s1.setDistanceCovered(7.5);

        s1.display();
        System.out.println(s2);

        System.out.println("Hashcode: " + s1.hashCode());
        System.out.println("Hashcode: " + s2.hashCode());
    }
}

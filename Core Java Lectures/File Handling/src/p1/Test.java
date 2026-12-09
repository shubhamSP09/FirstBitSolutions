package p1;

import java.io.*;

class Employoee implements Serializable {
    int id;
    String name;
    double salary;

    public Employoee() {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public Employoee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Id: " + this.id + "\nName: " + this.name + "\nSalary: " + this.salary + "\n";
    }
}


public class Test {

    static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("employee.data");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Employoee e1 = (Employoee) ois.readObject();
            System.out.println(e1);
        } catch (IOException e) {
            e.printStackTrace();
        } catch ( ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    static void main1(String[] args)  {
        Employoee e1 = new Employoee(101, "Shubham", 50000);
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        try {
            fos = new FileOutputStream("employee.data");
            oos = new ObjectOutputStream(fos);
            oos.writeObject(e1);
            System.out.println("Object written successfully");
        }catch (FileNotFoundException e) {
            System.out.println("File nahi mili bhai ");
        } catch (IOException e) {
            System.out.println("kuch to problem hai");
        }finally {
            try {
                fos.close();
                oos.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

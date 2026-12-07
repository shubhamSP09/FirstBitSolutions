import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeMap;
import java.util.TreeSet;

class Main {
    static void main(String[] args) {
//        TreeMap<MyKey, Employee> tree = new TreeMap<MyKey, Employee>();
//        HashSet<Employee> tree = new HashSet<>();
        HashMap<MyKey, Employee> map = new HashMap<MyKey, Employee>();
        map.put(new MyKey(101), new Employee(101, "shubham", 500000));
        map.put(new MyKey(103), new Employee(103, "shyam", 500000));
        map.put(new MyKey(101), new Employee(101, "Datta", 500000));
        map.put(new MyKey(104), new Employee(104, "Raghav", 500000));
        map.put(new MyKey(109), new Employee(109, "Swanand", 500000));
        System.out.print(map);

    }
}
public class MyKey implements Comparable<MyKey>{
    int key;
    public MyKey(int key){
        this.key = key;
    }

    @Override
    public String toString() {
        return "Key: " + this.key + "\n";
    }

    @Override
    public int compareTo(MyKey o) {
        return this.key - o.key;
    }
}

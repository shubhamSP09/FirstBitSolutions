public class MyKey {
    int key;
    public MyKey(int key){
        this.key = key;
    }

    @Override
    public String toString() {
        return "Key: " + this.key + "\n";
    }

    public int hashCode() {
        return this.key;
    }

    @Override
    public boolean equals(Object obj) {
        MyKey k1 = (MyKey) obj;
        return k1.key != this.key;
    }
}

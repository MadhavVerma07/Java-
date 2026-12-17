class Pair<K, V> {
    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

public class Problem5_GenericPair {
    public static void main(String[] args) {
        Pair<Integer, String> student = new Pair<>(101, "Aarav Sharma");
        System.out.println("Student Roll Number: " + student.getKey() + ", Name: " + student.getValue());

        Pair<String, Double> employee = new Pair<>("EMP502", 75000.50);
        System.out.println("Employee ID: " + employee.getKey() + ", Salary: " + employee.getValue());
    }
}

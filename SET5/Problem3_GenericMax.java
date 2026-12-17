public class Problem3_GenericMax {
    public static <T extends Comparable<T>> T findMax(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println("Max Integer: " + findMax(15, 42, 27));
        System.out.println("Max Double: " + findMax(3.14, 9.81, 2.71));
        System.out.println("Max String: " + findMax("Apple", "Orange", "Banana"));
    }
}

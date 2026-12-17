class Box<T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class Problem2_GenericBox {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>();
        intBox.setValue(42);
        System.out.println("Integer Box: " + intBox.getValue());

        Box<String> strBox = new Box<>();
        strBox.setValue("Hello Generics");
        System.out.println("String Box: " + strBox.getValue());

        Box<Double> doubleBox = new Box<>();
        doubleBox.setValue(3.14159);
        System.out.println("Double Box: " + doubleBox.getValue());
    }
}

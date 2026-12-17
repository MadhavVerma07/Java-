class A {
    void show(Object x) {
        IO.println("A-object");
    }
}

class B extends A {
    @Override
    void show(Object x) {
        IO.println("B-object");
    }

    void show(String x) {
        IO.println("B-string");
    }  
}

public class problem04 {
     void main() {
        A a = new B();

        a.show(1);
        a.show(a);
        a.show("Hello");
    }
}        
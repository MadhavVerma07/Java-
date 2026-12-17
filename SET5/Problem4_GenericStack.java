import java.util.ArrayList;

class Stack<T> {
    private ArrayList<T> items = new ArrayList<>();

    public void push(T item) {
        items.add(item);
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot pop.");
            return null;
        }
        return items.remove(items.size() - 1);
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot peek.");
            return null;
        }
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}

public class Problem4_GenericStack {
    public static void main(String[] args) {
        Stack<Integer> intStack = new Stack<>();
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);
        System.out.println("Integer Stack Peek: " + intStack.peek());
        System.out.println("Integer Stack Pop: " + intStack.pop());
        System.out.println("Integer Stack Pop: " + intStack.pop());
        System.out.println("Integer Stack Pop: " + intStack.pop());
        intStack.pop();

        System.out.println();

        Stack<String> strStack = new Stack<>();
        strStack.push("Java");
        strStack.push("Generics");
        System.out.println("String Stack Peek: " + strStack.peek());
        System.out.println("String Stack Pop: " + strStack.pop());
        System.out.println("Is String Stack empty? " + strStack.isEmpty());
        System.out.println("String Stack Pop: " + strStack.pop());
        System.out.println("Is String Stack empty? " + strStack.isEmpty());
    }
}

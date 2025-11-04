import java.util.*;

class Box<T> {
    private T value;
    void set(T value) { this.value = value; }
    T get() { return value; }
}

public class Lab8_GenericBox {
    public static void main(String[] args) {
        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        System.out.println("Integer Box: " + intBox.get());

        Box<String> strBox = new Box<>();
        strBox.set("Hello Generics");
        System.out.println("String Box: " + strBox.get());

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10); // autoboxing
        list.add(20);
        System.out.println("ArrayList: " + list);
    }
}

import java.util.*;

class Student {
    String name;
    int marks;
    Student(String n, int m) { name = n; marks = m; }
    public String toString() { return name + " - " + marks; }
}

public class Lab9_StudentList {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Alice", 85));
        students.add(new Student("Bob", 90));
        students.add(new Student("Charlie", 75));

        // Read
        System.out.println("All Students:");
        Iterator<Student> it = students.iterator();
        while (it.hasNext())
            System.out.println(it.next());

        // Update
        students.get(0).marks = 95;

        // Delete
        students.remove(2);

        System.out.println("\nUpdated List:");
        for (Student s : students)
            System.out.println(s);
    }
}

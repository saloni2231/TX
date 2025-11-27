import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class day1 {
    public static void main(String[] args) {
        ConcurrentHashMap<Integer, String> students = new ConcurrentHashMap<>();
        students.put(1, "Saloni");
        students.put(2, "Priya");
        students.put(3, "Nisha");
        students.put(4, "Karan");
        System.out.println("ConcurrentHashMap: " + students);
        System.out.println("Student at key 2: " + students.get(2));
        students.remove(3);
        System.out.println("After removing key 3: " + students);
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

}

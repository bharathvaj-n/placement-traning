import java.util.*;
import java.util.ArrayList;
public class stundentlist {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Bharath");
        students.add("Ajay");
        students.add("Suresh");
        students.add("Naresh");
        students.add("Ramesh");
        System.out.println("Students Name");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i+1) + "." + students.get(i));
        }   
    }
}
